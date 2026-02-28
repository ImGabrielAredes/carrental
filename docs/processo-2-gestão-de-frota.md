### 3.3.2 Processo 2 – GESTÃO DE FROTA



![Processo 2 BPMN](images/BPMN/Processo2BPMN.png "BPMN do Processo 2.")




**Atividade 1: Visualizar Veículos**
![Painel ADM](images/Wireframe/Processo2/Paineladm.png)

| **Campo**       | **Tipo**       | **Restrições**            | **Valor default** |
| --------------- | -------------- | ------------------------- | ----------------- |
| Foto do veículo | Imagem         | Formato válido (JPG/PNG)  |  |
| Nome do veículo | Caixa de Texto          | Obrigatório               |  |
| Descrição       | Area de Texto    | Até 500 caracteres        |       |
| Status          | Rótulo         | Disponível / Indisponível |    Disponível    |
| Valor diária    | Numérico (R\$) | ≥ 0                       | R\$ 0,00        |
| Valor por hora  | Numérico (R\$) | ≥ 0                       | R\$ 0,00        |

| **Comandos**            | **Destino**              | **Tipo** |
| ----------------------- | ------------------------ | -------- |
| Adicionar veículo       | Tela "Adicionar veículo" | default  |
| Detalhes                | Tela "Editar veículo"    | default  |
| Excluir (ícone lixeira) | Remove veículo da frota  | cancel   |


**Atividade 2: Adicionar veículo**
![Adicionar Veículo](images/Wireframe/Processo2/addveiculo.png)

| **Campo**               | **Tipo**         | **Restrições**              | **Valor default** |
| ----------------------- | ---------------- | --------------------------- | ----------------- |
| Foto do veículo         |  imagem | Formato válido (JPG/PNG)    |  |
| Modelo                  | Texto            | Obrigatório, máx. 100 chars | -                 |
| Descrição               | Area de Texto      | Até 500 caracteres          | -                 |
| Especificações técnicas | Area de texto  | Opcional                    | -                 |
| Valor por hora          | Numérico (R\$)   | ≥ 0                         | R\$ 0,00          |
| Valor diária            | Numérico (R\$)   | ≥ 0                         | R\$ 0,00          |
| Status                  | Dropdown         | Disponível / Indisponível   | Disponível                |

| **Comandos** | **Destino**                  | **Tipo** |
| ------------ | ---------------------------- | -------- |
| Concluir     | Salva e retorna ao painel    | default  |
| Cancelar     | Retorna ao painel sem salvar | cancel   |

**Atividade 3: Editar veiculo**
![Editar Veículo](images/Wireframe/Processo2/editveiculo.png)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
| Foto do veículo         |  imagem | Formato válido (JPG/PNG)                  |     |
| Nome do veículo         | Texto            | Obrigatório, máx. 100 chars               |           |
| Descrição               | Area de Texto      | Até 500 caracteres                        |    |
| Especificações técnicas | Area de Texto   | Opcional                                  |  |
| Valor por hora          | Numérico (R\$)   | ≥ 0                                       | R\$ 0,00        |
| Valor diária            | Numérico (R\$)   | ≥ 0                                       | R\$ 0,00        |
| Status                  | Dropdown         | Disponível / Indisponível / Em manutenção |  Em manutenção  |

| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Excluir carro      | Remove veículo da frota              | cancel   |
| Editar informações | Habilita edição dos campos           | default  |
| Concluir           | Salva alterações e retorna ao painel | default  |

**Atividade 4: Excluir veiculo**
![Editar Veículo](images/Wireframe/Processo2/excluirveiculo.jpg)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
| Tem certeza que deseja excluir este veiculo?          | texto   |                                       |  |



| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Excluir      | Remove veículo da frota              |    |
| Cancelar     | retorna a tela do veiculo painel |   |
