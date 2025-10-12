import React, { useState } from 'react';
import axios from 'axios';

const Login = ({ onLogin, onSwitch }) => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);

  const handleLogin = async () => {
    if (!username || !password) {
      alert('Please enter username and password');
      return;
    }

    setLoading(true);
    try {
      const res = await axios.post('http://192.168.31.23:8080/user/login', {
        username,
        password
      });

      alert('Login successful!');
      onLogin(res.data);
      setUsername('');
      setPassword('');
    } catch (err) {
      alert(err.response?.data?.message || err.response?.data || err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ width: '300px', margin: '0 auto', marginTop: '50px' }}>
      <h2>Login</h2>
      <input
        placeholder="Username"
        value={username}
        onChange={e => setUsername(e.target.value)}
        style={{ width: '100%', padding: '8px', marginBottom: '10px' }}
      />
      <input
        placeholder="Password"
        type="password"
        value={password}
        onChange={e => setPassword(e.target.value)}
        style={{ width: '100%', padding: '8px', marginBottom: '10px' }}
      />
      <button
        onClick={handleLogin}
        disabled={loading}
        style={{ width: '100%', padding: '10px' }}
      >
        {loading ? 'Logging in...' : 'Login'}
      </button>
      <p style={{ marginTop: '10px' }}>
        Don't have an account?{' '}
        <span style={{ color: 'blue', cursor: 'pointer' }} onClick={onSwitch}>
          Register
        </span>
      </p>
    </div>
  );
};

export default Login;
