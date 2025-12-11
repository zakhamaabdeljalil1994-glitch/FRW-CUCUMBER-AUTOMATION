Feature: je verifi la page Registre
  I want to use this template for my feature file
en tant que utilisateur je souhaite m enregistrer sur site mercury
  @register
  Scenario: je verifi la page Registre.
 Given je me connecte  sur l application mercury  
 When je clique sur le bouton register
 And je saisie le First Name "abdeljalil"
  And je saisie le First Last Name "zakhama"
  And je saisie le Phone "21913157"
  And je saisie le Email "zakhama.abdeljalil1994@gmail.com"
  And je saisie l Address "ragouba"
  And je saisie le City "bekalta"
  And je saisie le State/Province "monastir"
  And je saisie le Postal Code "5090"
   And je choisie le Country "tunisia"
  And je saisie le User Name "abdeljalil"
 And je saisie le password "06605502"
  And je saisie le Confirm Password "06605502"
 And je clique sur le bouton envoyer
 Then je me redirige vers la page register "Dear abdeljalil zakhama,"
  