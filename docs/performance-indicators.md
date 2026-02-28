## 5. Indicadores de desempenho

| **Indicador** | **Objetivos** | **Descrição** | **Fonte de dados** | **Fórmula de cálculo** |
| ---           | ---           | ---           | ---             | ---             |
| Taxa de aprovação de contratos | Acompanhar a efetividade do processo de aprovação de contratos | Percentual de contratos aprovados em relação ao total de aluguéis processados | Tabelas aluguel e contrato | (número de contratos com status APROVADO / número total de aluguéis) * 100 |
| Índice de devolução no prazo | Medir a pontualidade dos clientes nas devoluções | Percentual de aluguéis devolvidos antes ou na data prevista | Tabela aluguel | (número de aluguéis com data_devolucao ≤ data_devolucao_prevista / número total de aluguéis finalizados) * 100 |
| Receita média por aluguel | Acompanhar o desempenho financeiro das locações | Valor médio de receita gerada por aluguel realizado | Tabelas aluguel e contrato | (soma de todos os valores_total dos aluguéis + soma dos valores_adicional dos contratos) / número total de aluguéis finalizados |
| Taxa de contratos com observações | Identificar problemas e desvios nos aluguéis | Percentual de contratos que possuem observações registradas | Tabela contrato | (número de contratos com descricao_observacao não vazia / número total de contratos) * 100 |
| Utilização média da frota por período | Otimizar a alocação de recursos e identificar sazonalidade | Percentual médio de veículos alugados em relação ao total disponível em um período | Tabelas veiculo e aluguel | (número de aluguéis por período / (número total de veículos × número de dias do período)) * 100 |

_Obs.: todas as informações para gerar os indicadores devem estar no modelo relacional._
