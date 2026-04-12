<template>
    <div class="chat-wrapper">
        <h1>Chat Online</h1>
        <div class="panel">
            <div class="form-row">
                <label for="username">Username</label>
                <input id="username" v-model.trim="username" :disabled="connected">
            </div>
            <div class="button-row">
                <button @click="connect" :disabled="connected || !username">Connect</button>
                <button @click="disconnect" :disabled="!connected">Disconnect</button>
            </div>
            <div class="form-row">
                <label for="message">Tin nhắn</label>
                <input id="message" v-model.trim="message" :disabled="!connected" @keyup.enter="send">
            </div>
            <div class="button-row">
                <button @click="send" :disabled="!connected || !message">Send</button>
            </div>
        </div>

        <div class="content-grid">
            <div class="panel">
                <h2>Người đang online</h2>
                <ul class="online-list">
                    <li v-for="user in onlineUsers" :key="user">{{ user }}</li>
                </ul>
            </div>
            <div class="panel">
                <h2>Phòng chat</h2>
                <ul class="message-list">
                    <li v-for="(item, idx) in messages" :key="idx">
                        <strong>{{ item.sender }}:</strong> {{ item.content }}
                    </li>
                </ul>
            </div>
        </div>
    </div>
</template>

<script>
module.exports = {
    data() {
        return {
            stompClient: null,
            connected: false,
            username: '',
            message: '',
            messages: [],
            onlineUsers: []
        };
    },
    methods: {
        connect() {
            if (this.connected || !this.username) {
                return;
            }
            const socket = new SockJS('/ws');
            this.stompClient = Stomp.over(socket);
            this.stompClient.connect({}, () => {
                this.connected = true;
                this.stompClient.subscribe('/topic/public', (payload) => {
                    const data = JSON.parse(payload.body);
                    this.handleIncoming(data);
                });
                this.stompClient.send('/app/username', {}, JSON.stringify({
                    sender: this.username,
                    type: 'JOIN',
                    content: ''
                }));
            });
        },
        disconnect() {
            if (this.stompClient) {
                this.stompClient.disconnect(() => {
                    this.connected = false;
                    this.stompClient = null;
                    this.onlineUsers = [];
                });
            } else {
                this.connected = false;
            }
        },
        send() {
            if (!this.connected || !this.message) {
                return;
            }
            this.stompClient.send('/app/chat.send', {}, JSON.stringify({
                sender: this.username,
                content: this.message,
                type: 'CHAT'
            }));
            this.message = '';
        },
        handleIncoming(data) {
            if (Array.isArray(data.users)) {
                this.onlineUsers = data.users;
            } else if (typeof data.content === 'string' && (data.type === 'JOIN' || data.type === 'LEAVE')) {
                const parsed = data.content.split(',').map(item => item.trim()).filter(item => item.length > 0);
                this.onlineUsers = parsed;
            }

            if (data.type === 'CHAT') {
                this.messages.push({
                    sender: data.sender,
                    content: data.content
                });
            } else if (data.type === 'JOIN') {
                this.messages.push({
                    sender: 'Hệ thống',
                    content: (data.sender || 'Một người dùng') + ' đã tham gia phòng chat'
                });
            } else if (data.type === 'LEAVE') {
                this.messages.push({
                    sender: 'Hệ thống',
                    content: (data.sender || 'Một người dùng') + ' đã rời phòng chat'
                });
            }
        }
    }
};
</script>

<style scoped>
.chat-wrapper {
    display: flex;
    flex-direction: column;
    gap: 16px;
}
.panel {
    background: #fff;
    border-radius: 10px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
    padding: 16px;
}
.form-row {
    display: flex;
    flex-direction: column;
    gap: 6px;
    margin-bottom: 12px;
}
.form-row input {
    padding: 10px;
    border: 1px solid #d1d5db;
    border-radius: 6px;
}
.button-row {
    display: flex;
    gap: 8px;
    margin-bottom: 12px;
}
.button-row button {
    padding: 10px 14px;
    border: none;
    border-radius: 6px;
    background: #2563eb;
    color: #fff;
    cursor: pointer;
}
.button-row button:disabled {
    background: #9ca3af;
    cursor: not-allowed;
}
.content-grid {
    display: grid;
    grid-template-columns: 1fr 2fr;
    gap: 16px;
}
.online-list,
.message-list {
    margin: 0;
    padding-left: 18px;
}
</style>
