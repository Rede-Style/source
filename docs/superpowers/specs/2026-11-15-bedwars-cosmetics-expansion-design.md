# Expansão dos cosméticos do BedWars

## Intenção

Expandir a source atual de `D:\dunk-src` usando como referência o catálogo e os comportamentos encontrados em `zyypj/mush-kibe`, branch `feat/minigame-core`, commit `1d224d3ad60124c12f7d0c85eb9a3629334311e1` (consultado em 15/11/2026). A expansão deve completar as categorias e seus efeitos dentro da arquitetura já usada pelo projeto.

## Estado atual

- `BedCosmetic` já define vitória, madeira, mensagens de kill, cores e rastros. Os dados selecionados ficam em `BedMember`.
- O menu BedWars já abre seletores para essas categorias.
- Destruição de cama e final kill já usam colecionáveis e classes de efeito.
- O rastro de projétil, madeira e mensagens de kill já são lidos durante o jogo.
- O efeito de vitória está catalogado e selecionável, mas não encontrei consumo dele no fluxo de fim de partida.
- Não há uma categoria própria de aura.
- A source usa Bukkit/Spigot 1.8 e classes locais; a API da branch de referência não pode ser copiada diretamente sem trazer sua arquitetura.

## Resultado desejado

- Oferecer as categorias BedWars vistas na referência: destruição de cama, final kill, vitória, aura, rastros de projétil, mensagens de kill e madeira.
- Portar todas as opções dessas categorias existentes no commit de referência, mantendo as opções locais atuais e reutilizando equivalentes sem duplicar IDs.
- Preservar seleção e posse em `BedMember`, menus existentes e compatibilidade com a versão de servidor atual.
- Reproduzir as animações com as ferramentas locais de partículas, sons, entidades e tarefas agendadas.

## Abordagens consideradas

1. **Migrar o framework de cosméticos da branch de referência.** Traz a implementação mais próxima, mas exige importar uma arquitetura e API incompatíveis com o projeto atual. Não escolhida.
2. **Expandir o sistema local.** Reutiliza os colecionáveis, enum, menus, metadados e eventos existentes, adicionando a aura e ligando/expandindo as categorias e animações que faltam. Escolhida pelo usuário como “expandir”; minimiza mudanças transversais e mantém o código na versão 1.8 usada hoje.

## Desenho proposto

- Manter IDs dos cosméticos atuais para não invalidar seleções já salvas.
- Registrar os cosméticos de cama e final kill nos colecionáveis atuais; aproveitar tipos/classes existentes quando representarem o mesmo efeito e adicionar variantes da referência sem duplicar IDs.
- Estender `BedCosmetic` e o seletor atual para incluir aura e ampliar vitória, madeira, mensagens e rastros. A categoria aura deve salvar e restaurar a seleção no mesmo mecanismo de metadados.
- Executar o efeito de vitória uma vez quando a arena entra em `ENDING` (a fase local dura 15 segundos). Os jogadores vencedores são os atores; os jogadores e espectadores ainda na arena veem a cena. Limpar atores/tarefas quando a animação termina, a arena reinicia ou os espectadores deixam o mundo.
- Aplicar a aura como efeito visual persistente, com intervalo controlado e verificação de jogador online/em partida para não criar uma tarefa por tick sem limite.
- Manter os gatilhos existentes de destruição de cama, final kill, mensagem de kill, trilha de projétil e entrega de madeira; integrar os novos cosméticos nesses pontos, sem alterar regras de partida.
- Continuar usando as permissões/entitlements locais. Não introduzir um novo sistema de créditos ou uma migração de banco como parte desta expansão.

## Fora de escopo

- Substituir a arquitetura atual pelo framework inteiro da referência.
- Mudar regras, balanceamento, menus gerais ou inventários não relacionados aos cosméticos.
- Alterar economia ou níveis de permissão de cosméticos sem uma solicitação separada.

## Verificação

- Compilar os módulos afetados (`core`, `core-bukkit` e `bedwars`) com o JDK suportado pelo build.
- Inspecionar cada gatilho no código: seleção persiste, efeito correto dispara, e tarefas/entidades são encerradas no fim da cena.
- Preservar cobertura de testes existente; adicionar testes apenas se solicitado.

## Decisões de implementação

- Para cosméticos da referência sem equivalente visual direto na versão 1.8, a adaptação manterá o tema e o gatilho usando efeitos disponíveis no cliente 1.8.
- Os novos itens manterão as regras de acesso existentes no projeto; preços e monetização ficam fora deste desenho.
