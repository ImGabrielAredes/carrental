### 3.3.3 Processo 3 – Retirada de veiculos

![BPMN do PROCESSO 3](images/BPMN/Processo3BPMN.png " BPMN do Processo 3.")


**Visualizar veiculos**
![home](images/Wireframe/Processo3/home.jpg)

| **Campo**     | **Tipo**         | **Restrições**       | **Valor default** |
|---------------|------------------|----------------------|-------------------|
| Imagem carro  | Imagem           | Obrigatório          |                   |
| Nome do carro | Texto            | Obrigatório          |                   |
| Descrição     | Texto            | Opcional             |                   |
| Status        | Indicador        | Disponível / Indisponível | Disponível    |
| Preço/hora    | Numérico         | Obrigatório          | R$ 0,00           |
| Preço/diária  | Numérico         | Obrigatório          | R$ 0,00           |

| **Comando**      | **Destino**           | **Tipo**   |
|------------------|----------------------|------------|
| Alugar veículo   | Tela de Alugar veículo | default  |


**Alugar veiculo**
![alugar](images/Wireframe/Processo3/alugarveiculo.jpg)

| **Campo**          | **Tipo**    | **Restrições**       | **Valor default** |
|--------------------|-------------|----------------------|-------------------|
| Imagem carro       | Imagem      | Obrigatório          |                   |
| Modelo             | Texto       | Obrigatório          |                   |
| Especificações     | Texto       | Opcional             |                   |
| Status             | Indicador   | Disponível/Indisponível | Disponível     |
| Preço/hora         | Numérico    | Obrigatório          | R$ 0,00           |
| Preço/diária       | Numérico    | Obrigatório          | R$ 0,00           |

| **Comando**  | **Destino**             | **Tipo**   |
|--------------|-------------------------|------------|
| Cancelar     | Voltar para Home        | cancel     |
| Agendar      | Tela de Agendar veículo | default    |

**Agendar veiculo**
![agendar](images/Wireframe/Processo3/agendarveiculo.jpg)

| **Campo**          | **Tipo**       | **Restrições**            | **Valor default** |
|--------------------|----------------|---------------------------|-------------------|
| Data de retirada   | Data           | Obrigatório, formato DD/MM/AAAA |               |
| Data de devolução  | Data           | Obrigatório, formato DD/MM/AAAA |               |
| Item               | Texto          | Automático (ex: Diária xN) |                 |
| Valor individual   | Numérico       | Calculado                 | R$ 0,00           |
| Total a pagar      | Numérico       | Calculado                 | R$ 0,00           |

| **Comando**  | **Destino**             | **Tipo**   |
|--------------|-------------------------|------------|
| Cancelar     | Voltar para Alugar veículo | cancel  |
| Finalizar    | Tela de Pagamento       | default    |

**Aprovar contrato**
![aprovar contrato](images/Wireframe/Processo3/contratospendentes.jpg)

| **Campo**           | **Tipo**        | **Restrições**           | **Valor default** |
| ---                 | ---             | ---                      | ---                       |
| Imagem do veículo   | Imagem          | obrigatório              |  |
| Modelo do veículo   | Texto           | obrigatório              |   |
| Data de retirada    | Caixa de Texto  | formato DD/MM/AAAA       |               |
| Data de devolução   | Caixa de Texto  | formato DD/MM/AAAA       |                 |
| Valor               | Texto           | somente leitura          |                 |
| Contratante         | Texto           | obrigatório              |  |
| Telefone de contato | Caixa de Texto  | formato numérico         |               |
| Status              | Texto destacado | Disponível / Pendente            |  Disponível     |

| **Comandos**       | **Destino**               | **Tipo**   |
| ---                | ---                        | ---        |
| Aprovar            | Aprovar contrato pendente  | default    |
| Concluir           | Finalizar tela/retornar    | default    |



**Alterar status do veiculo**
![Editar Veículo](images/Wireframe/Processo2/editveiculo.png)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
| Foto do veículo         |  imagem | Formato válido (JPG/PNG)                  |     |
| Nome do veículo         | Texto            | Obrigatório, máx. 100 chars               |            |
| Descrição               | Area de Texto      | Até 500 caracteres                        |    |
| Especificações técnicas | Area de Texto   | Opcional                                  |   |
| Valor por hora          | Numérico (R\$)   | ≥ 0                                       |         |
| Valor diária            | Numérico (R\$)   | ≥ 0                                       |         |
| Status                  | Dropdown         | Disponível / Indisponível / Em manutenção | Em manutenção  |

| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Excluir carro      | Remove veículo da frota              | cancel   |
| Editar informações | Habilita edição dos campos           | default  |
| Concluir           | Salva alterações e retorna ao painel | default  |

**Finalizar aluguel do veiculo no sistema**
![Editar Veículo](images/Wireframe/Processo3/confirmaretirada.jpg)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
|       |  |                |     |


| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Sim | finaliza o processo de aluguel              | button   |
| Não | retorna a contratos ativos         |  button |
