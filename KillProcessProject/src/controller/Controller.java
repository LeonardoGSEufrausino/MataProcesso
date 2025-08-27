package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Controller {

	private String os() {
		return System.getProperty("os.name").toLowerCase();
	}

	public void listaProcessos() {
		String os = os();
		String command = os.contains("win") ? "tasklist /fo table" : "ps -ef";
		try {
			@SuppressWarnings("deprecation")
			Process process = Runtime.getRuntime().exec(command);
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void mataPid(String pid) {
		String os = os();
		String command = os.contains("win") ? "taskkill /PID " + pid : "kill -9 " + pid;
		try {
			@SuppressWarnings("deprecation")
			Process process = Runtime.getRuntime().exec(command);
			process.waitFor();
			System.out.println("Processo com PID " + pid + " finalizado.");
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void mataNome(String nome) {
		String os = os();
		String command = os.contains("win") ? "taskkill /IM " + nome : "pkill -f " + nome;
		try {
			@SuppressWarnings("deprecation")
			Process process = Runtime.getRuntime().exec(command);
			process.waitFor();
			System.out.println("Processo " + nome + " finalizado.");
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
	}
}
