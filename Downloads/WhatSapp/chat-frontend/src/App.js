import React, { useState } from 'react';
import Register from './components/Register';
import Login from './components/Login';
import ChatWindow from './components/ChatWindow';

function App() {
  const [user, setUser] = useState(null);
  const [view, setView] = useState('login'); // 'login' | 'register' | 'chat'

  const handleLogin = (loggedInUser) => {
    setUser(loggedInUser);
    setView('chat');
  };

  const handleRegister = (registeredUser) => {
    setUser(registeredUser);
    setView('chat');
  };

  const handleLogout = () => {
    setUser(null);
    setView('login');
  };

  return (
    <div>
      {!user && view === 'login' && (
        <Login onLogin={handleLogin} onSwitch={() => setView('register')} />
      )}
      {!user && view === 'register' && (
        <Register onRegister={handleRegister} onSwitch={() => setView('login')} />
      )}
      {user && <ChatWindow user={user} onLogout={handleLogout} />}
    </div>
  );
}

export default App;
