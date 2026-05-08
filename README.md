# Ponderada 01 - M10

Nesta ponderada, o desafio era encontrar o erro no repositório base que tinhamos e expandir o lançamento de dados para outros tipos de dados, usando Kotlin e Jetpack Compose. 

## Configuração do ambiente

Comecei instalando o Android Studio pelo Snap. Durante essa etapa, tive alguns problemas com a versão do AGP, o Android Gradle Plugin, porque a configuração do projeto precisava estar compatível com a versão usada pelo Gradle e pelo Android Studio.

Depois de ajustar o ambiente, tentei executar o aplicativo pelo emulador do Android Studio. Porém, o emulador acabou travando meu computador, então precisei mudar a estratégia de teste. Peguei um tablet do laboratório e rodei o app diretamente nele. Com o dispositivo físico, consegui executar o projeto corretamente e seguir com os ajustes da atividade.

## Correção da lógica do D6

O primeiro erro que corrigi foi na lógica do dado `D6`. Antes, o sorteio estava usando uma lógica que retornava valores de `0` até `5`. Isso estava errado, porque um dado de seis lados precisa retornar valores de `1` até `6`.

Para corrigir isso, alterei o sorteio para:

```kotlin
"D6" -> Random.nextInt(1, 7)
```

## Adição dos outros dados

Depois da correção do `D6`, comecei a pensar em como adicionar outros tipos de dados na interface sem deixar o código repetitivo demais. A ideia foi criar uma lista com as opções disponíveis:

```kotlin
val dados = listOf("D6", "D10", "D20", "D100")
```

Com essa lista, consegui gerar os botões de seleção dinamicamente usando um `forEach`. Assim, cada dado aparece como uma opção na tela, usando `RadioButton`.

Também usei um estado para guardar qual dado está selecionado:

```kotlin
var dadoSelecionado by remember { mutableStateOf("D6") }
```

Esse estado é importante porque a interface em Compose se atualiza conforme o valor muda. Quando eu seleciono outro dado, o app sabe qual opção está ativa e usa esse valor na hora do sorteio.

## Sorteio dinâmico com `when`

Para cada tipo de dado, eu precisava de um intervalo diferente. Por isso, usei uma estrutura `when`, que nada mais é que um switch case:

```kotlin
val valorSorteado = when (dadoSelecionado) {
    "D6" -> Random.nextInt(1, 7)
    "D10" -> Random.nextInt(1, 11)
    "D20" -> Random.nextInt(1, 21)
    "D100" -> Random.nextInt(1, 101)
    else -> 0
}
```

Com isso, o app consegue trocar a regra de sorteio automaticamente de acordo com o dado selecionado.

## Parte do "ir além": imagens para o D6

Depois de deixar a lógica dos dados funcionando, implementei a parte visual extra: mostrar a imagem da face sorteada quando o dado selecionado for o `D6`.

As imagens usadas nessa parte são as minhas imagens das faces do dado. Elas estavam originalmente em SVG, dentro da pasta `app/src/main/res/drawable/dado/`. O problema é que o Android não acessa diretamente SVG em subpastas como recurso de `R.drawable`. Por isso, usei versões em XML no formato `VectorDrawable`, que é o padrão do Android para imagens vetoriais em `res/drawable`.

Ou seja, visualmente são as mesmas faces do dado que eu tinha colocado no projeto, mas em um formato que o Android consegue carregar pelo código com `R.drawable.dado_face_1`, `R.drawable.dado_face_2` e assim por diante.

Para isso, criei um estado para guardar a imagem que deve aparecer na tela:

```kotlin
var imagemDoDado by remember { mutableStateOf<Int?>(null) }
```

Também criei uma função para decidir qual imagem usar de acordo com o resultado:

```kotlin
private fun imagemParaResultado(dadoSelecionado: String, valorSorteado: Int): Int? {
    if (dadoSelecionado != "D6") {
        return null
    }

    return when (valorSorteado) {
        1 -> R.drawable.dado_face_1
        2 -> R.drawable.dado_face_2
        3 -> R.drawable.dado_face_3
        4 -> R.drawable.dado_face_4
        5 -> R.drawable.dado_face_5
        6 -> R.drawable.dado_face_6
        else -> null
    }
}
```

Essa função retorna uma imagem apenas quando o dado selecionado é o `D6`. Para `D10`, `D20` e `D100`, ela retorna `null`, então nenhuma imagem é exibida.

Na interface, usei o `Image` do Compose com `painterResource`:

```kotlin
imagemDoDado?.let { imagem ->
    Image(
        painter = painterResource(id = imagem),
        contentDescription = descricaoImagemDoDado,
        modifier = Modifier.size(128.dp)
    )
}
```

Como `imagemDoDado` pode ser `null`, a imagem só aparece quando existe uma face do `D6` para mostrar.


