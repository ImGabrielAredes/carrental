### 3.3.4 Processo 4 – Devolução de veiculo

![BPMN do PROCESSO 4](images/BPMN/Processo4-BPMN.png " BPMN do Processo 4.")


**Verficar contratos ativos**
![contratosatv](images/Wireframe/Processo4/contratosativos.jpg)
| **Campo**           | **Tipo**         | **Restrições** | **Valor default** |
| ---                 | ---              | ---            | ---               |
| Nome do veículo     | Texto            | Somente leitura| |
| Data de retirada    | Data             | Formato DD/MM/AAAA | -              |
| Data de devolução   | Data             | Formato DD/MM/AAAA | -              |
| Valor total         | Numérico         | Moeda BRL      |       |
| Contratante         | Texto            | Somente leitura|   |
| Telefone de contato | Numérico (texto) | Máscara (99) 99999-9999 | -          |
| Status              | Texto (badge)    | Somente leitura|          |

| **Comandos**         | **Destino**                      | **Tipo**   |
| ---                  | ---                              | ---        |
| Finalizar            | Tela de devolução/finalização    | default    |
| Concluir             | Voltar para menu principal       | default    |

**Visualizar detalhes do contrato**
![viewdet](images/Wireframe/Processo4/detalhescontrato.jpg)
| **Campo**           | **Tipo**       | **Restrições** | **Valor default** |
| ---                 | ---            | ---            | ---               |
| Data de retirada    | Data           | Formato DD/MM/AAAA | -              |
| Data de devolução   | Data           | Formato DD/MM/AAAA | -              |
| Item                | Texto          | Somente leitura|  |
| Valor individual    | Numérico       | Moeda BRL      |        |
| Total a pagar       | Numérico       | Moeda BRL      |       |

| **Comandos**         | **Destino**                   | **Tipo**   |
| ---                  | ---                           | ---        |
| Adicionar observação | Tela de adicionar observação  | default    |
| cancelar             | Volta para contratos ativos   | cancel     |
| Finalizar            | Geração de QR Code PIX        | default    |

**Adicionar observações**
![addobs](images/Wireframe/Processo4/addobservação.jpg)
| **Campo**             | **Tipo**         | **Restrições**                 | **Valor default** |
| ---                   | ---              | ---                            | ---               |
| Tipo de observação    | Caixa de seleção | Obrigatório, lista pré-definida | -                 |
| Descreva o ocorrido   | Caixa de texto   | Texto livre, até 500 caracteres | -                 |
| Valor adicional       | Numérico         | Moeda BRL, somente leitura     | |

| **Comandos**         | **Destino**                 | **Tipo**   |
| ---                  | ---                         | ---        |
| cancelar             | Volta para tela anterior    | cancel     |
| Adicionar            | Salvar observação e retornar | default   |


**Cobrar cliente**
![pagamento](images/Wireframe/Processo4/pagamento.jpg)

| **Campo**           | **Tipo**         | **Restrições** | **Valor default** |
| ---                 | ---              | ---            | ---               |
| Valor a pagar       | Numérico         | Moeda BRL      | R$ 8.880,00       |
| QR Code PIX         | Imagem gerada    | Somente leitura| -                 |

| **Comandos**         | **Destino**                   | **Tipo**   |
| ---                  | ---                           | ---        |
| Concluir             | Finalizar processo/volta a contratos ativos  | default    |

**Confirmar devolução do veiculo no sistema**
![Editar Veículo](images/Wireframe/Processo4/confirmadevolução.jpg)

| **Campo**               | **Tipo**         | **Restrições**                            | **Valor default** |
| ----------------------- | ---------------- | ----------------------------------------- | ----------------- |
|       |  |                |     |


| **Comandos**       | **Destino**                          | **Tipo** |
| ------------------ | ------------------------------------ | -------- |
| Sim | finaliza o processo de devolução              | button   |
| Não | retorna ao qr code         |  button |

