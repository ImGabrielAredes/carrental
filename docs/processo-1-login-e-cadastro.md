### 3.3.1 Processo 1 – LOGIN E CADASTRO

- O primeiro processo é o cadastro/login de cliente. Nesse protótipo inicial ele possui uma direção única que apenas considera o interesse total do usuário na aplicção tendo como destino o login dele na aplicação.
Possíveis melhorias:
Alguma via alternativa caso o usuário perdesse o interesse no meio do caminho?
Simplificaçao no começo, para algo mais direto, como começar já logando/cadastrando?

Em seguida, apresente o modelo do processo 1, descrito no padrão BPMN._

![ BPMN do PROCESSO 1](images/BPMN/Processo1BPMN.png "BPMN do Processo 1.")

#### Detalhamento das atividades

**Atividade 1 - Login**
![Login](images/Wireframe/Processo1/login.jpg)

| Campo   | Tipo           | Descrição                  |
| ------- | -------------- | -------------------------- |
| Usuário | Input text     | Nome de usuário para login |
| Senha   | Input password | Senha do usuário           |

| Comando     | Tipo  | Descrição                                    |
| ----------- | ----- | -------------------------------------------- |
| Registrar   | Botão | Envia credenciais para validação             |
| Cadastre-se | Link  | Redireciona para tela de cadastro de usuário |
| Clique aqui | Link  | Redireciona para tela de cadastro de locador |


**Atividade 2 - Preencher formulário Cliente**
![Cadastro 1](images/Wireframe/Processo1/cadastro1.jpg)

| Campo           | Tipo           | Descrição                        |
| --------------- | -------------- | -------------------------------- |
| Nome de usuário | Input text     | Nome de identificação do usuário |
| E-mail          | Input email    | Endereço de e-mail               |
| Senha           | Input password | Senha do usuário                 |

| Comando        | Tipo  | Descrição                      |
| -------------- | ----- | ------------------------------ |
| Voltar a login | Botão | Retorna para tela de login     |
| Registrar      | Botão | Confirma o cadastro do usuário |

**Atividade 3 Preencher formulário Locador**
![Cadastro 2](images/Wireframe/Processo1/cadastro2.jpg)

| Campo           | Tipo           | Descrição                        |
| --------------- | -------------- | -------------------------------- |
| Nome de usuário | Input text     | Nome de identificação do locador |
| E-mail          | Input email    | Endereço de e-mail               |
| Senha           | Input password | Senha do locador                 |
| Tipo de usuário | Dropdown       | Seleciona categoria do locador   |

| Comando        | Tipo  | Descrição                      |
| -------------- | ----- | ------------------------------ |
| Voltar a login | Botão | Retorna para tela de login     |
| Registrar      | Botão | Confirma o cadastro do locador |

**Atividade 4 Editar locador**
![Editar Admin](images/Wireframe/Processo1/editadmin.jpg)

| **Campo**       | **Tipo**        | **Restrições**        | **Valor default**       |
| ---             | ---             | ---                   | ---                     |
| Nome de usuário | Caixa de Texto  | Somente leitura/editar |       |
| Senha           | Caixa de Texto  | mínimo de 8 caracteres |                 |
| Nome Atendente  | Caixa de Texto  | obrigatório            |  |
| Senha de acesso | Caixa de Texto  | gerada automaticamente |  |

| **Comandos**         | **Destino**                   | **Tipo**   |
| ---                  | ---                            | ---        |
| Editar (ícone lápis) | Editar campo selecionado        | default    |
| Excluir (ícone lixeira) | Remover atendente            | cancel     |
| Novo                 | Adicionar novo atendente        | default    |
| Voltar               | Retorna à tela anterior         | cancel     |
| Salvar               | Salvar alterações feitas        | default    |

**Atividade 5 Edição de dados cliente**
![Editar usuario](images/Wireframe/Processo1/editusuario.jpg)

| **Campo**             | **Tipo**        | **Restrições**          | **Valor default**       |
| ---                   | ---             | ---                     | ---                     |
| Nome de usuário       | Caixa de Texto  | obrigatório             |     |
| Senha                 | Caixa de Texto  | mínimo de 8 caracteres  |                 |
| Telefone para contato | Caixa de Texto  | formato numérico        |             |
| Contratos ativos      | Bloco de Texto  | somente leitura         |  |

| **Comandos**         | **Destino**                   | **Tipo**   |
| ---                  | ---                            | ---        |
| Editar (ícone lápis) | Editar campo selecionado        | default    |
| Voltar               | Retorna à tela anterior         | cancel     |
| Salvar               | Salvar alterações feitas        | default    |

**Atividade 4: Excluir**
![Editar Veículo](images/Wireframe/Processo1/excluiratendente.jpg)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
| Tem certeza que deseja excluir este atendente?          | texto   |                                       |  |



| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Excluir      | Remove o registro do atendente             |    |
| Cancelar     | retorna a tela do veiculo painel |   |


