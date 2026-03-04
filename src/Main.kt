fun main() {

    val listaDeRegras = listOf(

        Requisito("Mínimo de 5 caracteres") {
            it.length >= 5
        },

        Requisito("Deve conter pelo menos uma letra maiúscula") {
            it.any { c -> c.isUpperCase() }
        },

        Requisito("Deve conter pelo menos um número") {
            it.any { c -> c.isDigit() }
        },


        Requisito("Deve conter o ano da ultima conquista do Internacional (2025)") {
            it.contains("2025")
        },


        Requisito("Deve conter o melhor time do sul escrito em letra maiúscula") {
            it.contains("INTERNACIONAL")
        },

        Requisito("Deve conter a ultima letra do nome do programador que criou esse sistema em minúsculo") {
            it.contains("o")
        },

    )

    var senhaAprovada = false

    do {
        println("\nSistema criado por Carlos Augusto - 03/03/2026:")
        println("\nDigite sua senha:")
        val entrada = readLine() ?: ""

        var erroEncontrado: String? = null

        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ ERRO: $erroEncontrado")
        } else {
            println("✅ SUCESSO! Sua senha foi aceita pelo Overlord. PARABÉNS MEU QUERIDO")
            senhaAprovada = true
        }

    } while (!senhaAprovada)
}