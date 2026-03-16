## Navegação Multiplataforma com KMP e Compose Navigation

Questão: "Durante o desenvolvimento desta atividade, qual diferença você percebeu entre o modelo tradicional de Multi-Activity  (Android Nativo) e o modelo de Single Activity aplicado ao contexto Multiplataforma? Como isso impacta o reaproveitamento de código entre Android e iOS?"

Resposta: A principal diferença percebida é que no Multi-Activity cada tela é uma Activity separada, gerenciada pelo sistema Android. O compartilhamento de Dados entre telas é mais complexo, exigindo Intent extras, Parcelable ou repositórios locais para passar dados complexos. As regras de negócio tendem a ficar acopladas à Activity, dificultando a migração para iOS.

Já no Modelo Single Activity, uma única MainActivity hospeda Fragments ou Composables. Outro ponto é que a navegação é lógica, não do sistema. O estado da UI é mantido mais facilmente. Os componentes compartilham o mesmo ViewModel ou repositório, facilitando a passagem de dados.
