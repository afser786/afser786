// src/ws/websocket.js
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

const WS_URL = 'http://192.168.31.23:8080/ws'; 

let stompClient = null;

export const connectWebSocket = (onMessageReceived) => {
  const socket = new SockJS(WS_URL);
  stompClient = new Client({
    webSocketFactory: () => socket,
    onConnect: () => {
      stompClient.subscribe('/topic/messages', (message) => {
        onMessageReceived(JSON.parse(message.body));
      });
    },
  });

  stompClient.activate();
};

export const sendMessageWS = (message) => {
  if (stompClient && stompClient.connected) {
    stompClient.publish({ destination: '/app/chat', body: JSON.stringify(message) });
  }
};
