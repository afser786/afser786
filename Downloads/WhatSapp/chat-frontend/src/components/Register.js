import React, { useState } from 'react';
import axios from 'axios';

const Register = ({ onRegister, onSwitch }) => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [loading, setLoading] = useState(false);

  const handleRegister = async () => {
    if (!username || !password) {
      alert('Please enter both username and password');
      return;
    }

    setLoading(true);
    try {
      const res = await axios.post('http://192.168.31.23:8080/user/register', {
        username,
        password
      });

      alert('Registration successful!');
      onRegister(res.data);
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
      <h2>Register</h2>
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
        onClick={handleRegister}
        disabled={loading}
        style={{ width: '100%', padding: '10px' }}
      >
        {loading ? 'Registering...' : 'Register'}
      </button>
      <p style={{ marginTop: '10px' }}>
        Already have an account?{' '}
        <span
          style={{ color: 'blue', cursor: 'pointer' }}
          onClick={onSwitch}
        >
          Login
        </span>
      </p>
    </div>
  );
};

export default Register;
