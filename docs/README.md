# Carrental System


**Pedro Henrique Matos Pinto, pedromatos970@gmail.com**

**Caio César Falinacio dos Santos, caiofalinacio@gmail.com**

**Henrique Lobo Leite Neves, neveshenrique050@gmail.com**

**Guilherme Francisco Costa, guilherme484p@gmail.com**

**Gabriel de Souza Aredes, gabrielaredes1@gmail.com**

---

Professores:

** Prof.Eveline **

** Prof.Juliana **

** Prof. Nome do Prof 3 **

---

_Curso de Engenharia de Software_

_Instituto de Informática e Ciências Exatas – Pontifícia Universidade Católica de Minas Gerais (PUC MINAS), Belo Horizonte – MG – Brasil_

---

**Resumo** 

_O trabalho teve como foco o desenvolvimento do CarRentalSystem, que visa auxiliar pequenas locadoras, que por sua vez não possuem tanta visibilidade ou evolução tecnológica em um mercado competitivo como o setor automobilístico. Propusemos uma forma de acelerar seus processos com o cliente, agilizando burocracias e aprimorando os fluxos. Para isso, foram desenvolvidas funções ligadas à todas as atividades, desde o login de usuário ao check-in/check-out do veiculo, promovendo a praticidade para os usuários do software_

---

# Relatório do Sistema 

## 1. Introdução

_Este documento apresenta o projeto de desenvolvimento de um sistema web, o CarRental System, voltado para pequenas locadoras de veículos independentes localizadas em cidades de pequeno e médio porte. O objetivo é otimizar e modernizar processos ainda muito dependentes de métodos fragmentados, oferecendo uma solução acessível que automatiza desde a visualização e reserva do veículo pelo cliente até a gestão administrativa da frota._  

### 1.1 Contextualização  

_O presente trabalho insere-se no contexto de modernização digital do setor de locação de veículos, onde a demanda por veículos para curtas e médias distâncias tem crescido, seja para viagens regionais, compromissos familiares ou substituição temporária do transporte público. Muitas locadoras independentes, que atuam em bairros ou municípios do interior, ainda utilizam sistemas distintos e pouco integrados, o que gera ineficiências e limita a competitividade. 
 Segundo a Associação Brasileira de Locadoras de Automóveis (ABLA), o setor segue em crescimento contínuo. Em 2024, cerca de 46% das locadoras foram destinadas ao aluguel de curto prazo para turismo, lazer, motoristas de aplicativo e viagens eventuais. Ademais, 52% dos contratos firmados no último ano estavam ligados à terceirização de frotas, evidenciando a diversificação por demanda.
 O setor se mostra promissor: de acordo com a AUTODATA, o faturamento líquido das pequenas e médias locadoras crescer em 35% em 2019 em relação ao ano anterior.
 Com o aumento da demanda por locação com a ascensão de plataformas como Uber e 99 foi impulsionado o crescimento das locadoras de menor porte, já que elas se adaptaram oferecendo planos semanais ou mensais com menos burocracia e seguro incluso, consolidando-se em pequenas regiões, segundo dados da ABLA (2021)._  

### 1.2 Problema  

_As locadoras independentes, em sua maioria, já utilizam ferramentas digitais básicas para apoiar sua operação, como planilhas, aplicativos de mensagens, softwares financeiros e agendas eletrônicas. No entanto, o uso de múltiplos sistemas desconectados gera ineficiência, retrabalho e falta de integração entre os processos. Essa fragmentação dificulta o controle da disponibilidade dos veículos, a gestão centralizada da frota. Diante disso, este projeto propõe o desenvolvimento de uma ferramenta **centralizada, dinâmica e acessível**, que proporcione maior organização e fluidez ao gestor da locadora, ao mesmo tempo em que oferece **praticidade, clareza e autonomia ao cliente** no processo de reserva e locação._  

### 1.3 Objetivo geral  

_Desenvolver uma aplicação web centralizada que permita ao cliente visualizar os veículos disponíveis, escolher o modelo desejado, verificar sua disponibilidade e realizar a reserva online, enquanto automatiza o fluxo de locação e a gestão da frota para a locadora._  

#### 1.3.1 Objetivos específicos  

1. **Implementar o processo de cadastro de usuário**, garantindo segurança e validação no registro de novos clientes.
2. **Implementar a gestão da frota**, possibilitando ao administrador cadastrar, editar e alterar o status dos veículos em tempo real.  
3. **Desenvolver o processo de seleção e retirada do veículo**, permitindo ao cliente visualizar a frota disponível, filtrar opções, verificar a disponibilidade em tempo real e agendar a retirada.
4. **Desenvolver o processo de devolução do veículo**, registrando o estado do carro, encerrando o contrato e calculando eventuais custos adicionais.  

### 1.4 Justificativas  

A escolha desse tema se justifica pela constatação de que pequenas locadoras independentes enfrentam desvantagens competitivas em relação às grandes empresas, principalmente pela fragmentação de seus processos em diferentes sistemas e ferramentas. Ao propor este sistema, buscamos oferecer uma solução unificada que aumente a eficiência operacional dessas locadoras, melhore a experiência do cliente e contribua para a sustentabilidade do negócio em mercados locais.
 Este documento apresenta o projeto de desenvolvimento de um sistema web, o CarRental System, voltado para pequenas locadoras de veículos independentes localizadas em cidades de pequeno e médio porte. O objetivo é otimizar e modernizar processos ainda muito dependentes de métodos fragmentados, oferecendo uma solução acessível que automatiza desde a visualização e reserva do veículo pelo cliente até a gestão administrativa da frota.  

---

## 2. Participantes do processo  

- **Cliente:** Indivíduo que busca agilidade e conveniência no processo de locação. Seu papel é visualizar os veículos disponíveis, comparar opções, verificar preços e disponibilidade, realizar reservas e efetuar pagamentos online.  
- **Atendente:** Funcionário da locadora que utiliza a plataforma para verificar reservas, registrar condições dos veículos nos processos de check-in (retirada) e check-out (devolução), além de formalizar os contratos de locação.  
- **Administrador:** Gestor do negócio que utiliza o painel administrativo para cadastrar veículos, alterar seu status operacional, acompanhar indicadores de desempenho (ocupação da frota, faturamento, etc.) e definir políticas de preços.  


## 3. Modelagem do processo de negócio

### 3.1. Análise da situação atual
 Atualmente, as pequenas locadoras independentes realizam a gestão de suas operações utilizando ferramentas desconectadas e de uso geral, como planilhas eletrônicas para controle da frota, aplicativos de mensagens para comunicação com clientes, e agendas digitais para marcação de reservas. Esse modelo descentralizado apresenta várias limitações:

- **Falta de integração entre sistemas**: os dados da frota, reservas, contratos e pagamentos ficam dispersos, exigindo retrabalho manual.  
- **Risco de inconsistências**: a atualização em diferentes sistemas aumenta a chance de erro, como informações divergentes de disponibilidade do mesmo veículo.  
- **Baixa eficiência**: os funcionários perdem tempo conciliando dados de várias fontes, em vez de focar na experiência do cliente.  
- **Experiência limitada para o cliente**: muitas vezes o cliente precisa entrar em contato por telefone ou mensagens para confirmar informações, sem ter clareza sobre disponibilidade em tempo real.  

_Esses fatores contribuem para um processo mais lento e disperso na locação de veiculos em locadoras independentes e regionais, diferentemente das grandes locadoras que já oferecem plataformas digitais integradas e de fácil uso._  

---
### 3.2. Descrição geral da proposta de solução

 A proposta apresentada com o CarRental System é oferecer uma plataforma **centralizada, dinâmica e acessível**, projetada especificamente para as necessidades de locadoras independentes em cidades pequenas e médias. O sistema permitirá integrar, em um único ambiente, todo o ciclo de locação: desde a visualização e escolha do veículo pelo cliente até a devolução e controle administrativo da frota.

**Principais características da solução:**  
- Centralização dos dados da frota, contratos e reservas em um único sistema.  
- Disponibilização de um portal para clientes, que poderão visualizar veículos, verificar disponibilidade, realizar reservas e efetuar pagamentos online.  
- Ferramentas de apoio ao atendente, otimizando os processos de retirada e devolução com registros digitais.  
- Painel administrativo para o gestor com ferramentas de controle de frota e status.  

**Limites da proposta:**  
- O sistema é voltado para pequenas e médias locadoras independentes; não contempla inicialmente integrações complexas com grandes redes ou sistemas corporativos robustos.  
- O escopo inicial se restringe à gestão de frota, catalogo de veiculos, reservas, e centralização de dados não abrangendo funcionalidades avançadas como gestão financeira, programas de fidelidade ou integrações com companhias aéreas e hotéis.  

**Oportunidades de melhoria para o negócio:**  
- Maior eficiência operacional com eliminação de redundâncias e retrabalhos.  
- Experiência mais prática e transparente para o cliente, que poderá verificar preços e disponibilidade em tempo real.  
- Apoio à tomada de decisão do administrador com relatórios e indicadores centralizados.  
- Aumento da competitividade das locadoras independentes motivando o desenvolvimento do mercado local.
    
### 3.3. Modelagem dos processos

[PROCESSO 1 - Login e cadastro](processo-1-login-e-cadastro.md "Detalhamento do Processo 1.")

[PROCESSO 2 - Gestão de frota](processo-2-gestão-de-frota.md "Detalhamento do Processo 2.")

[PROCESSO 3 - Retirada de veículo](processo-3-retirada-de-veiculo.md "Detalhamento do Processo 3.")

[PROCESSO 4 - Devolução de veículo](processo-4-devolução-de-veiculo.md "Detalhamento do Processo 4.")

## 4. Projeto da solução

_O documento a seguir apresenta o detalhamento do projeto da solução. São apresentadas duas seções que descrevem, respectivamente: modelo relacional e tecnologias._

[Projeto da solução](solution-design.md "Detalhamento do projeto da solução: modelo relacional e tecnologias.")


## 5. Indicadores de desempenho

_O documento a seguir apresenta os indicadores de desempenho dos processos._

[Indicadores de desempenho dos processos](performance-indicators.md)


## 6. Interface do sistema

_A sessão a seguir apresenta a descrição do produto de software desenvolvido._ 

[Documentação da interface do sistema](interface.md)

## 7. Conclusão

_O projeto CarRental System consolida-se como uma resposta estratégica e tecnológica às disparidades enfrentadas por pequenas e médias locadoras de veículos em um mercado dominado por grandes corporações. Ao desenvolver uma plataforma centralizada e acessível, o sistema ataca diretamente a fragmentação operacional que limita o crescimento de negócios locais, promovendo a transição de métodos manuais e desconexos para um sistema digital e integrado.

A solução proposta busca suavizar os principais desafios identificados, como a redundância de dados e a ineficiência no atendimento. A implementação de recursos essenciais, desde a gestão dinâmica da frota e o controle de status dos veículos até a automação dos fluxos de check-in e check-out, oferece aos gestores uma visão panorâmica do negócio, ao mesmo tempo que proporciona ao cliente final a autonomia e a transparência exigidas pelo consumidor atualmente.

O desenvolvimento fundamentado em boas práticas de Engenharia de Software e o uso de tecnologias robustas garantem uma arquitetura segura, escalável e de alta performance. Além disso, a estruturação baseada em processos de negócio bem definidos permite não apenas a execução fluida das locações, mas também o monitoramento de indicadores de desempenho vitais para a tomada de decisões estratégicas.

Em resumo, o CarRental System não apenas moderniza a infraestrutura tecnológica de locadoras independentes, mas atua como um catalisador de competitividade. O projeto demonstra como a tecnologia pode ser aplicada para nivelar o campo de atuação no setor automobilístico regional, entregando eficiência operacional para a empresa e uma experiência de mobilidade superior para o cliente._

# REFERÊNCIAS

**[1.1]** - _ASSOCIAÇÃO BRASILEIRA DAS LOCADORAS DE AUTOMÓVEIS (ABLA). **Anuário Brasileiro do Setor de Locação de Veículos 2024. São Paulo: ABLA, 2024**. Disponível em: https://www.abla.com.br/dados-do-setor. Acesso em: 01 dez. 2025._

**[1.2]** - _AUTODATA. Locadoras de veículos registram recordes em 2019 e setor fatura bilhões. **Agência AutoData**, São Paulo, mar. 2020. Seção Notícias. Disponível em: https://www.autodata.com.br. Acesso em: 01 dez. 2025._

**[1.3]** - _ASSOCIAÇÃO BRASILEIRA DAS LOCADORAS DE AUTOMÓVEIS (ABLA). **Anuário Brasileiro do Setor de Locação de Veículos 2021. São Paulo: ABLA, 2021**. E-book. Disponível em: https://www.abla.com.br/dados-do-setor. Acesso em: 01 dez. 2025._

# APÊNDICES

## Apêndice A - Código fonte

[Código do front-end](../src/back/src/main/resources) -- repositório do código do front-end

[Código do back-end](../src/back)  -- repositório do código do back-end


## Apêndice B - Apresentação final


[Slides da apresentação final](presentations/)


[Vídeo da apresentação final](video/)






