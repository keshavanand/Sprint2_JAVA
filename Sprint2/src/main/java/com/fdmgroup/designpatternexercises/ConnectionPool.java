package com.fdmgroup.designpatternexercises;

import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	private static ConnectionPool instance;
	private List<Object> connections;
	
	private ConnectionPool() {
		connections = new ArrayList<>();
	}
	
	public static synchronized ConnectionPool getInstance() {
		if (instance == null) {
            instance = new ConnectionPool();
        }
		return instance;
	}

	public List<Object> getConnections() {
		return connections;
	}
	
	public Object borrowConnection() {
		return connections.removeFirst();
	}

	public void addConnection(Object connection) {
		connections.add(connection);
	}
}
