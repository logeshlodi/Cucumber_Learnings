# language: fr
@i18n
Fonctionnalité: Gherkin dans une autre langue
  La première ligne choisit la langue des mots-clés. Gherkin connaît plus de
  70 langues. Les définitions d'étapes utilisent les annotations du paquet
  io.cucumber.java.fr, mais la correspondance se fait sur le texte.

  Contexte:
    Soit une session d'apprentissage en français

  Scénario: Ouvrir une leçon
    Quand j'ouvre la leçon "Les bases de Gherkin"
    Alors la leçon ouverte est "Les bases de Gherkin"

  Plan du scénario: Compter les leçons terminées
    Quand je termine <nombre> leçons
    Alors j'ai terminé <nombre> leçons

    Exemples:
      | nombre |
      | 1      |
      | 3      |
