package Projetos;







import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

	public class Aplicativo extends Application {
	private String meuemail = "andersonfdl@.com";
	private String minhasenha = "286941";
	private Stage janela;
	private Scene login;
	private Scene todolist;
	private String guardarlista = "aplicativo.txt";
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		janela = primaryStage;
		primeiraTela();
		segundaTela();
		janela.setScene(login);
		janela.setTitle("Tela de Login");
		janela.show();
		
}
	private void primeiraTela() {
		VBox box = new VBox();
		box.getStyleClass().add("tela-login");
		box.setAlignment(Pos.CENTER);
		box.setSpacing(30);
		Label titulo = new Label("Bem Vindo");
		titulo.getStyleClass().add("fonte");
		HBox emailBox = new HBox();
		emailBox.setAlignment(Pos.CENTER);
		emailBox.setSpacing(10);
		Label emailTxt = new Label("Email:");
		emailTxt.getStyleClass().add("fonte2");
		TextField email = new TextField();
		email.getStyleClass().add("dados");
		
		HBox senhaBox = new HBox();
		senhaBox.setAlignment(Pos.BOTTOM_CENTER);
		senhaBox.setSpacing(10);
		Label senhaTxt = new Label("Senha:");
		senhaTxt.getStyleClass().add("fonte2");
		PasswordField senha = new PasswordField();
		senha.getStyleClass().add("dados");
		
		HBox botaoBox = new HBox();
		botaoBox.setAlignment(Pos.CENTER);
		botaoBox.setSpacing(10);
		
		Button entrar = new Button("Entrar");
		 entrar.getStyleClass().add("botao1");
		
		entrar.setOnAction( e ->{
			
			String entraremail = email.getText();
			String entrarsenha = senha.getText();
			if (entraremail.equals(meuemail) && entrarsenha.equals(minhasenha)) {
				janela.setScene(todolist);
				janela.setTitle("Lista de Tarefas");
				
			}
				
			
		
		});
			
			
		
		
		Button cancelar = new Button("Cancelar");
		cancelar.getStyleClass().add("botao2");
		cancelar.setOnAction(e -> System.exit(0));
		
		box.getChildren().add(titulo);
		emailBox.getChildren().add(emailTxt);
		emailBox.getChildren().add(email);
		senhaBox.getChildren().add(senhaTxt);
		senhaBox.getChildren().add(senha);
		botaoBox.getChildren().add(entrar);
		botaoBox.getChildren().add(cancelar);
		
		box.getChildren().add(emailBox);
		box.getChildren().add(senhaBox);
		box.getChildren().add(botaoBox);
		login = new Scene(box, 400, 400);
		login.getStylesheets().add(estilo);
		login.getStylesheets().add("https://fonts.googleapis.com/css2?family=Lora");
		
		
	}
	
	private void segundaTela() {
		VBox box2 = new VBox();
		box2.getStyleClass().add("fundo-todolist");
		box2.setAlignment(Pos.CENTER);
		box2.setSpacing(20);
		Label texto = new Label("Lista de Tarefas");
		texto.getStyleClass().add("fonte");
		TextField lista = new TextField();
		lista.getStyleClass().add("dados");
		lista.setPromptText("Digite Aqui!");
		lista.setMaxWidth(300);
		
		HBox botoes = new HBox();
		botoes.setAlignment(Pos.BOTTOM_CENTER);
		botoes.setSpacing(10);
		Button adicionar = new Button("Adicionar");
		adicionar.getStyleClass().add("bt-a");
		Button remover = new Button("Remover");
		remover.getStyleClass().add("bt-r");
		Button sair = new Button("Sair");
		sair.getStyleClass().add("bt-s");
		sair.setOnAction(e ->System.exit(0));
		
		ListView<String> tela = new ListView<>();
		ObservableList<String> itens = FXCollections.observableArrayList();
		tela.setItems(itens);
		tela.getStyleClass().add("tarefas");
		
		
		carregarLista(itens);

		adicionar.setOnAction(e ->{
			String item = lista.getText().trim().toUpperCase();
			if (!item.isEmpty()) {
				itens.add(item);
				lista.clear();
			}
		});
		
		remover.setOnAction(e ->{
			String itemSelecionado = tela.getSelectionModel().getSelectedItem();
			if (itemSelecionado !=  null) {
				itens.remove(itemSelecionado);
			}
		});
		
		
		box2.getChildren().add(texto);
		box2.getChildren().add(lista);
		box2.getChildren().add(tela);
		box2.getChildren().add(botoes);
		botoes.getChildren().add(adicionar);
		botoes.getChildren().add(remover);
		botoes.getChildren().add(sair);
		
		janela.setOnCloseRequest(e->salvarLista(itens));
		
		todolist = new Scene(box2, 500, 700);
		todolist.getStylesheets().add(estilo);
	}
	
	private void carregarLista(ObservableList<String> itens) {
		Path path = Paths.get(guardarlista);
		
		if(Files.exists(path)) {
			try {
				List<String> linhas = Files.readAllLines(path);
				itens.addAll(linhas);
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
	}
	
	private void salvarLista(ObservableList<String>itens) {
		try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(guardarlista))){
			
			for(String item : itens) {
				writer.write(item);
				writer.newLine();
				
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	String estilo = getClass().getResource("/Projetos/Aplicativo.css").toExternalForm();
	public static void main(String[] args) {
		launch(args);
	}

}
