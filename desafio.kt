// Definindo as entidades do domínio

// Enum para representar os níveis de formação
enum class Nivel { BASICO, INTERMEDIARIO, AVANCADO }

// Classe que representa um Conteúdo Educacional
data class ConteudoEducacional(
    val nome: String,
    val duracao: Int = 60 // duração em minutos
)

// Classe que representa um Aluno
data class Aluno(
    val nome: String,
    val email: String
)

// Classe que representa uma Formação
class Formacao(
    val nome: String,
    val nivel: Nivel,
    private val conteudos: MutableList<ConteudoEducacional> = mutableListOf(),
    private val alunosMatriculados: MutableSet<Aluno> = mutableSetOf()
) {
    // Propriedade calculada para duração total
    val duracaoTotal: Int
        get() = conteudos.sumOf { it.duracao }
    
    // Método para adicionar conteúdo
    fun adicionarConteudo(conteudo: ConteudoEducacional) {
        conteudos.add(conteudo)
    }
    
    // Método para matricular aluno
    fun matricular(aluno: Aluno) {
        alunosMatriculados.add(aluno)
        println("Aluno ${aluno.nome} matriculado na formação $nome!")
    }
    
    // Método para matricular vários alunos de uma vez
    fun matricular(vararg novosAlunos: Aluno) {
        novosAlunos.forEach { matricular(it) }
    }
    
    // Método para listar alunos matriculados
    fun listarAlunos() {
        println("\nAlunos matriculados na formação $nome:")
        alunosMatriculados.forEachIndexed { index, aluno ->
            println("${index + 1}. ${aluno.nome} (${aluno.email})")
        }
    }
    
    // Método para listar conteúdos
    fun listarConteudos() {
        println("\nConteúdos da formação $nome:")
        conteudos.forEachIndexed { index, conteudo ->
            println("${index + 1}. ${conteudo.nome} (${conteudo.duracao} minutos)")
        }
        println("Duração total: $duracaoTotal minutos")
    }
}

fun main() {
    // Criando alguns conteúdos educacionais
    val conteudoKotlin = ConteudoEducacional("Introdução ao Kotlin", 120)
    val conteudoOOP = ConteudoEducacional("Orientação a Objetos com Kotlin")
    val conteudoDS = ConteudoEducacional("Estruturas de Dados em Kotlin", 180)
    
    // Criando uma formação
    val formacaoKotlin = Formacao(
        nome = "Kotlin Experience",
        nivel = Nivel.INTERMEDIARIO
    )
    
    // Adicionando conteúdos à formação
    formacaoKotlin.adicionarConteudo(conteudoKotlin)
    formacaoKotlin.adicionarConteudo(conteudoOOP)
    formacaoKotlin.adicionarConteudo(conteudoDS)
    
    // Criando alguns alunos
    val aluno1 = Aluno("João Silva", "joao@email.com")
    val aluno2 = Aluno("Maria Souza", "maria@email.com")
    val aluno3 = Aluno("Carlos Oliveira", "carlos@email.com")
    
    // Matriculando alunos
    formacaoKotlin.matricular(aluno1)
    formacaoKotlin.matricular(aluno2, aluno3)
    
    // Listando informações
    formacaoKotlin.listarConteudos()
    formacaoKotlin.listarAlunos()
    
    // Tentando matricular o mesmo aluno novamente
    formacaoKotlin.matricular(aluno1) // Não será adicionado novamente (Set)
}