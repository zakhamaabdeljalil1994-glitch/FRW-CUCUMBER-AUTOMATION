


Feature: je verifi la page d authentification
  I want to use this template for my feature file
en tant que utilisateur je souhaite me connecter au site mercury
  @connexion
  Scenario: je verifi la page Authentication.
 Given je me connecte  sur l application mercury  
 When je saisie le username  "test"
 And je saisie le password "test"
 And je clique sur le bouton submit 
 Then je me redirige vers la page home "Login Successfully"
 