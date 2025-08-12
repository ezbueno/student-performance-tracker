# Student Performance Tracker

Sistema para acompanhamento de desempenho acadêmico de estudantes, desenvolvido em Java com interface de linha de comando.

## 📋 Funcionalidades

- ✅ Registrar novos estudantes
- ✅ Listar estudantes cadastrados
- ✅ Registrar notas por matéria
- ✅ Visualizar notas dos estudantes
- ✅ Calcular médias individuais
- ✅ Exibir estudantes com maiores e menores médias
- ✅ Interface intuitiva via terminal

## 🏗️ Arquitetura

O projeto segue uma estrutura organizada por responsabilidades:

```
developer.ezandro/
├── app/
│   └── Main.java                    # Ponto de entrada da aplicação
├── exception/
│   └── StudentNotFoundException.java # Exceção customizada
├── model/
│   ├── Score.java                   # Entidade nota
│   ├── Student.java                 # Entidade estudante
│   ├── StudentAverage.java          # DTO para médias de estudantes
│   └── Subject.java                 # Entidade matéria
├── ui/
│   ├── Menu.java                    # Controlador principal do menu
│   └── display/
│       └── MenuDisplay.java         # Responsável pela exibição da interface
├── util/
│   ├── ScoreChecker.java           # Utilitários para verificar notas
│   └── StudentChecker.java          # Utilitários para verificar estudantes
└── validator/
    ├── InputValidator.java          # Validações de entrada do usuário
    └── ScoreValidator.java          # Validações específicas de notas
```

## 🚀 Como Executar

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/ezbueno/student-performance-tracker.git
   cd student-performance-tracker
   ```

2. **Compile o projeto:**
   ```bash
   javac -d out src/developer/ezandro/**/*.java
   ```

3. **Execute a aplicação:**
   ```bash
   java -cp out developer.ezandro.app.Main
   ```

## 💻 Uso do Sistema

Ao executar, o sistema apresentará o menu principal:

```
=== Student Performance Tracker ===
[1] Register new student
[2] List registered students
[3] Register score for student
[4] View student scores
[5] Calculate average scores
[6] Show students with highest and lowest average scores
[7] Exit
```

### Fluxo de Uso Recomendado:

1. **Registre estudantes** (opção 1)
2. **Registre notas** para os estudantes (opção 3)
3. **Visualize as médias** (opção 5)
4. **Compare desempenhos** (opção 6)

## 🔧 Tecnologias Utilizadas

- **Java 17+** (Records, Text Blocks, Pattern Matching)
- **Streams API** para processamento de dados
- **Optional** para tratamento de valores opcionais
- **AtomicInteger** para geração de IDs únicos

## 📊 Funcionalidades Detalhadas

### Registro de Estudantes
- Validação de nome obrigatório
- Validação de email com formato básico (@)
- Geração automática de ID sequencial

### Sistema de Notas
- Notas de 0 a 100
- Associação estudante-matéria-nota
- Cálculo automático de médias
- Identificação de maiores e menores desempenhos

### Validações Implementadas
- Campos obrigatórios não podem estar vazios
- IDs devem existir no sistema
- Notas devem estar no intervalo 0-100
- Emails devem conter '@'

## 🏛️ Padrões de Design Aplicados

- **Single Responsibility Principle**: Cada classe tem uma responsabilidade específica
- **Singleton Pattern**: Menu controlado por instância única
- **Strategy Pattern**: Diferentes validadores para diferentes tipos de entrada
- **Factory Pattern**: Criação de objetos através de construtores específicos

## 🛠️ Desenvolvimento

Este projeto foi desenvolvido seguindo boas práticas de programação orientada a objetos e princípios SOLID.

## 🤝 Contribuição

Para contribuir com o projeto:

1. Fork o repositório
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -m 'feat: add nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

## 📝 Convenção de Commits

O projeto segue a convenção de commits semânticos:

- `feat:` - Nova funcionalidade
- `fix:` - Correção de bug
- `refactor:` - Refatoração de código
- `docs:` - Alterações na documentação
- `style:` - Formatação, sem mudanças no código
- `test:` - Adição ou correção de testes
- `improve:` - Melhorias gerais

## 📄 Licença

Este projeto está sob licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

**Desenvolvido com ❤️ em Java**