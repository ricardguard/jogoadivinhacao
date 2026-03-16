import java.util.Stack
import java.util.Collections
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val baralho = mutableListOf<Int>()
    val pilhaCartas = Stack<Int>()
    var pontuacao = 0

    // 1. Criar lista de cartas (ex: 1 a 13 de 4 naipes = 52 cartas)
    for (i in 1..13) {
        repeat(4) { baralho.add(i) }
    }

    // 2. Embaralhar as cartas
    Collections.shuffle(baralho)

    // 3. Empilhar as cartas (Pilha/Stack)
    baralho.forEach { pilhaCartas.push(it) }

    println("--- Jogo da Adivinhação com Pilha (Stack) ---")
    println("As cartas foram embaralhadas e empilhadas.")
    println("Tente adivinhar o número da carta do topo (1 a 13)!")

    // Loop do jogo
    while (pilhaCartas.isNotEmpty()) {
        println("\nCartas restantes no monte: ${pilhaCartas.size}")
        print("Qual o número da carta do topo? (Digite 0 para sair): ")
        
        val palpite = try {
            scanner.nextInt()
        } catch (e: Exception) {
            println("Entrada inválida! Digite um número.")
            scanner.next() // Limpa o buffer
            continue
        }

        if (palpite == 0) break

        // Pega a carta do topo da pilha (Stack)
        val cartaTopo = pilhaCartas.pop()

        if (palpite == cartaTopo) {
            println("PARABÉNS! Você acertou. A carta era $cartaTopo.")
            pontuacao += 10
        } else {
            println("ERROU! A carta era $cartaTopo.")
            pontuacao -= 2
        }
        
        println("Sua pontuação atual: $pontuacao")
    }

    println("\n--- FIM DE JOGO ---")
    println("Placar Final: $pontuacao pontos.")
}
