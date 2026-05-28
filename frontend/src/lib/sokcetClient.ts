import SockJS from "sockjs-client/dist/sockjs";
import { Client } from "@stomp/stompjs";

const socket = new SockJS("http://localhost:8080/ws");

export const stompClient = new Client({
  webSocketFactory: () => socket,

  reconnectDelay: 5000,

  onConnect: () => {
    console.log("Connected to WebSocket");
  },

  onStompError: (frame) => {
    console.error("Broker error:", frame);
  },
});
