package Projetos;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ListaDeTarefas extends Application {
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.show();
		primaryStage.setTitle("Lista de Tarefas");
		
		
		VBox telalogin = new VBox();
		Label titulo = new Label("Minha Lista de Tarefas");
		
		HBox email = new HBox();
		Label emailtitulo = new Label("Email:");
		TextField emailtexto = new TextField();
		
		HBox senha = new HBox();
		Label senhatitulo = new Label("Senha:");
		TextField senhatexto = new TextField();
		
		VBox botoes = new VBox();
		Button entrar = new Button("Entrar");
		Button sair = new Button("Sair");
		
		email.getChildren().add(emailtitulo);
		email.getChildren().add(emailtexto);
		senha.getChildren().add(senhatitulo);
		senha.getChildren().add(senhatexto);
		botoes.getChildren().add(entrar);
		botoes.getChildren().add(sair);
		
	//	TextField escrever = new TextField();
	//	Button adicionar = new Button();
	//	Button remover = new Button();
	//	Button sair = new Button();
		
		telalogin.getChildren().add(titulo);
		telalogin.getChildren().add(email);
		telalogin.getChildren().add(senha);
		telalogin.getChildren().add(botoes);
	//	telalogin.getChildren().add(escrever);
	//	telalogin.getChildren().add(adicionar);
	//	telalogin.getChildren().add(remover);
	//	telalogin.getChildren().add(sair);
		
		telalogin.setAlignment(Pos.TOP_CENTER);
		telalogin.setSpacing(30);
		email.setAlignment(Pos.CENTER);
		email.setSpacing(10);
		senha.setAlignment(Pos.BOTTOM_CENTER);
		senha.setSpacing(10);
		botoes.setAlignment(Pos.CENTER);
		botoes.setSpacing(10);
		Scene cena = new Scene(telalogin, 400, 400);
		primaryStage.setScene(cena);
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
