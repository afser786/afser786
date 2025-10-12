import React, { useState, useEffect } from 'react';
import SockJS from 'sockjs-client';
import { Client } from '@stomp/stompjs';

const ChatWindow = ({ user, onLogout }) => {
  const [messages, setMessages] = useState([]);
  const [stompClient, setStompClient] = useState(null);
  const [inputMessage, setInputMessage] = useState('');

  useEffect(() => {
    const socket = new SockJS('http://192.168.31.23:8080/ws'); // use PC's LAN IP
    const client = new Client({
      webSocketFactory: () => socket,
      onConnect: () => {
        client.subscribe('/topic/messages', message => {
          setMessages(prev => [...prev, JSON.parse(message.body)]);
        });
      }
    });
    client.activate();
    setStompClient(client);

    return () => client.deactivate();
  }, []);


  const sendMessage = () => {
    if (!inputMessage.trim() || !stompClient) return;

    const messageObj = {
      sender: user.username,
      content: inputMessage.trim()
    };

    stompClient.publish({ destination: '/app/chat', body: JSON.stringify(messageObj) });
    setInputMessage('');
  };

  const handleKeyDown = (e) => {
    if (e.key === 'Enter') {
      sendMessage();
    }
  };

  return (
    <div style={{ width: '400px', margin: '0 auto', marginTop: '50px' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '10px' }}>
        <h2>Chat App</h2>
        <button onClick={onLogout}>Logout</button>
      </div>

      <div style={{
        border: '1px solid #ccc',
        height: '300px',
        overflowY: 'auto',
        padding: '10px',
        marginBottom: '10px'
      }}>
        {messages.map((msg, index) => (
          <div key={index} style={{ marginBottom: '5px' }}>
            <strong>{msg.sender}: </strong>{msg.content}
          </div>
        ))}
      </div>

      <input
        type="text"
        placeholder="Type a message"
        value={inputMessage}
        onChange={e => setInputMessage(e.target.value)}
        onKeyDown={handleKeyDown}
        style={{ width: '80%', padding: '8px' }}
      />
      <button onClick={sendMessage} style={{ width: '18%', marginLeft: '2%', padding: '8px' }}>
        Send
      </button>
    </div>
  );
};

export default ChatWindow;
