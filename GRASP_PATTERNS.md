# Aplicação dos Padrões GRASP

Este projeto foi refatorado para aplicar os padrões GRASP (General Responsibility Assignment Software Patterns). Abaixo estão as melhorias implementadas:

## Padrões GRASP Aplicados

### 1. Information Expert
**Princípio**: Atribuir responsabilidades à classe que possui a informação necessária para cumpri-las.

**Implementações**:
- **`Product`**: Conhece seu próprio preço e descrição
- **`SaleItem`**: Calcula seu próprio total (amount × price)
- **`Sale`**: Calcula o total geral da venda e gerencia seus itens
- **`ConsoleSalePresenter`**: Conhece como formatar e exibir dados no console

### 2. Creator
**Princípio**: Atribuir a responsabilidade de criar objetos à classe que possui as informações necessárias ou que usa intensivamente o objeto criado.

**Implementações**:
- **`ProductFactory`**: Responsável por criar objetos `Product`
- **`Sale.createSaleItem()`**: Factory method para criar `SaleItem` 
- **`SaleController`**: Coordena a criação de objetos relacionados à venda

### 3. Controller
**Princípio**: Atribuir a responsabilidade de coordenar e controlar as operações do sistema a uma classe específica.

**Implementações**:
- **`SaleController`**: Coordena todas as operações de venda, desde a criação de produtos até a apresentação dos resultados

### 4. Low Coupling (Baixo Acoplamento)
**Princípio**: Reduzir dependências entre classes.

**Implementações**:
- **Interface `SalePresenter`**: Separada do modelo, permitindo diferentes implementações de apresentação
- **Organização em pacotes**: `model`, `presenter`, `controller`, `view`
- **Uso de interfaces**: Reduz dependência de implementações concretas

### 5. High Cohesion (Alta Coesão)
**Princípio**: Manter responsabilidades relacionadas juntas na mesma classe.

**Implementações**:
- **`Product`**: Focado apenas em dados do produto
- **`SaleItem`**: Responsável apenas por um item de venda
- **`Sale`**: Gerencia apenas operações relacionadas à venda
- **`ConsoleSalePresenter`**: Focado apenas na apresentação em console

## Estrutura do Projeto Refatorada

```
src/
├── controller/
│   └── SaleController.java      # Coordena operações de venda
├── model/
│   ├── Product.java             # Entidade produto
│   ├── ProductFactory.java      # Factory para produtos  
│   ├── Sale.java               # Entidade venda
│   └── SaleItem.java           # Item de venda
├── presenter/
│   └── SalePresenter.java      # Interface para apresentação
└── view/
    ├── ConsoleSalePresenter.java # Implementação console
    └── Main.java               # Ponto de entrada
```

## Benefícios Alcançados

1. **Manutenibilidade**: Cada classe tem responsabilidades bem definidas
2. **Extensibilidade**: Fácil adicionar novas formas de apresentação
3. **Testabilidade**: Classes com responsabilidades específicas são mais fáceis de testar
4. **Reutilização**: Componentes podem ser reutilizados em diferentes contextos
5. **Baixo Acoplamento**: Mudanças em uma classe afetam minimamente outras classes

## Exemplo de Uso

```java
// Criação do presenter
SalePresenter presenter = new ConsoleSalePresenter();

// Criação do controller
SaleController controller = new SaleController(presenter);

// Processamento da venda
controller.processSale();
```

## Padrões de Validação

- **`Product`**: Valida descrição e preço não-negativos
- **`SaleItem`**: Valida produto válido e quantidade positiva
- **`Sale`**: Valida itens não-nulos antes de adicionar

## Melhorias de Design

- **Defensive Copy**: `Sale.getItems()` retorna cópia para proteger encapsulamento
- **Immutability**: Campos finais em `Product`
- **Factory Methods**: Centralizam criação de objetos
- **Separação de Responsabilidades**: Apresentação separada da lógica de negócio
