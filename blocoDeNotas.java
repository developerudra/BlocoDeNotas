import java.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.scanner;

public class BlocoDeNotas extends JFrame implements ActionListener {

    private JTextArea areaTexto;
    private JMenuBar barraMenu;
    private JMenu menuArquivo;
    private JMenuItem itemNovo, itemAbrir, itemSalvar, itemSair;

    public BlocoDeNotas()
{
    super("blobo de notas simples");

    //configuraçoes basicas da janela
    setSize(800, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    //1. area de texto
    areaTexto = new JTextArea();
    //adciona a area de texto a um JScrollOPlane para ter barras de rolagem
    JSscrollPlane painelRolagem = new JScrollPane(areaTexto);
    add(painelROlagem);
    //2. barra de menu
    barraMenu = new JMenuBar();

    //menu arquivo
    menuArquivo = new JMenu("arquivo");
    
    //4. itens do menu arquivo
    itemNovo = new JMenuItem("novo");
    itemAbrir = new JMenuItem("abrir...");
    itemSalvar = new JMenuItem("salvar...");
    itemSair = new JMenuItem("sair");

    //adciona um listener (ouvinte a açao) para cada item
    itemNovo.addActionListener(this);
    itemAbrir.addActionListener(this);
    itemSalvar.addActionListener(this);
    itemSair.addActionListener(this);

    //adciona os itens ao menu "arquivo"
    menuArquivo.add(itemNovo);
    menuArquivo.add(itemAbrir);
    menuArquivo.add(itemSalvar);
    menuArquivo.addSeparator(); //linha divisoria
    menuArquivo.add(itemSair);

    //adciona o memu a barra de menu
    barraMenu.add(menuArquivo);

    //define a  barra de menu na janela
    setJMenuBar(barraMenu);

    //torna a janela visivel
    setVisible(true);

}
//metodo que é chamado quando um item de menu é clicado
@override
public void actionPerformed(ActionEvent e) {
    Sriing comando - e.getActionnCommand();

    switch (comando) {
        case "novo":
            areaTexto.setText("");
            break;
        case "abrir...":
            abrirArquivo();
            break;
        case "salvar...":
            salvarArquivo();
            break
        case "sair":
            system.exit(0);
            break;
    }
}
//metodo para salvar o conteudo
private void salvarArquivo() {
    JFileChooser seletorArquivo = new JFileChooser();
    // abre a acaia de dialogo "salvar"
    int opcao = seletorArquivo.showSaveDiaolog(this);

    if (opcao == JFileChooser.APPROVE_OPTION) {
        File arquivo = seletorArquivo.getSelectedFile();
        try (FileWriter escritor = new FileWriter(arquivo)) {
            areaTexto.write(escritor);
        } ccatch (IOException ex) {
            JOptionPane.showMessageDialog(thos, "erro ao salvar o arquivo: " + ex.getMessage(), "erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
//metodo para abrir um arquivo
private void abrirArquivo() {
    JFileChooser seletorArquivo = new JFileChooser();
    //abre a caixa de dialogo "abrir"
    int opcao = seletorArquivo.showOpenDialog(this);

    if (opcao == JFileChooser.APROVE_OPTION) {
        File arquivo = seletorArquivo.getSelectedFile();
        try {
            // le o conteudo do arquivo e define na area de texto
            String conteudo = new Scanner(arquivo).useDelimeter("\\Z").next();
            areaTexto.setText(conteudo);
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "arquivo não encontrado.", "erro", JOptionPene.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "erro ao abrir arquivo:" + ex.getMessage(), "erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}

//Método principal para rodar o aplicativo
public static void main(String[] args) {
    //cria a interface na thread de despacho de ev eventos do swing (melhor pratica)
    SwingUtilities.invokeLater(() - new BlocoDeNotas());
    }
}
