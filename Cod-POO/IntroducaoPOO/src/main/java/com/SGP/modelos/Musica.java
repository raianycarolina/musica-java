ppackage com.sgp.modelos;  // Declaração do pacote

public class Musica {
    
    private String album;  // Atributo privado, acessível somente dentro da classe Musica
    private String artista;  // Atributo privado, acessível somente dentro da classe Musica
    private int anoLancamento;  // Atributo privado, acessível somente dentro da classe Musica

    // Construtor que recebe album, artista e ano de lançamento como parâmetros
    public Musica(String album, String artista, int anoLancamento) {
        this.album = album;
        this.artista = artista;
        this.anoLancamento = anoLancamento;
    }

    // Construtor sobrecarregado que inicializa com valores padrão
    public Musica() {
        this.album = "Album Desconhecido";
        this.artista = "Artista Desconhecido";
        this.anoLancamento = 2000;
    }

    // Método que exibe informações da música
    public void exibirInformacoes() {
        System.out.println("Álbum: " + album + " | Artista: " + artista + " | Ano de Lançamento: " + anoLancamento);
    }

    // Métodos Getters e Setters para acesso controlado aos atributos privados
    
    // Retorna o nome do álbum
    public String getAlbum() {
        return album;
    }

    // Retorna o nome do artista
    public String getArtista() {
        return artista;
    }

    // Retorna o ano de lançamento
    public int getAnoLancamento() {
        return anoLancamento;
    }

    // Define um novo nome para o álbum
    public void setAlbum(String album) {
        this.album = album;
    }

    // Define um novo nome para o artista
    public void setArtista(String artista) {
        this.artista = artista;
    }

    // Define um novo ano de lançamento
    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    // Sobrescrita do método toString para uma representação textual do objeto
    @Override
    public String toString() {
        return "Musica [album=" + album + ", artista=" + artista + ", anoLancamento=" + anoLancamento + "]";
    }
}