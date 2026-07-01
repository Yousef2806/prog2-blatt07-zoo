Aufgabe 3
1. Generics
Wo helfen Ihnen die Generics im Zoo-Szenario, Fehler bereits zur Compile-Zeit zu vermeiden?
Generics sorgen für Typsicherheit.
Falsche Tierarten können nicht in ein ungeeignetes Gehege eingefügt werden.
Fehler werden bereits beim Kompilieren erkannt.
Nennen Sie ein Beispiel aus Ihrer Implementierung, bei dem falsche Tier-Gehege-Kombinationen durch den Typchecker verhindert werden.
Ein Aquarium akzeptiert nur Fish.
Ein Terrarium akzeptiert nur Reptile.
Ein MammalHouse akzeptiert nur Mammal.
Ein CatHouse akzeptiert nur Lion.


2. Logging
Warum ist systematisches Logging mit einem Logger und Log-Leveln sinnvoller als Ausgaben mit IO.println?
Log-Level können gezielt ein- oder ausgeschaltet werden.
Meldungen sind besser strukturiert.
Logging eignet sich für größere Programme und zur Fehlersuche.
IO.println erzeugt unstrukturierte Konsolenausgaben.
In welchen Situationen würden Sie die Log-Level INFO, WARNING und SEVERE verwenden?
INFO: Methodenaufrufe und normale Programmabläufe.
WARNING: Wenn ein Tier oder Gehege nicht gefunden wird.
SEVERE: Bei schwerwiegenden Fehlern, z. B. ungültigen Parametern oder inkonsistenten Daten.


3. Streams
Wo haben Ihnen Streams im Vergleich zu klassischen Schleifen beim Formulieren Ihrer Abfragen geholfen? Wo wurde es eher unübersichtlich?
Streams erleichtern das Filtern, Gruppieren und Sammeln von Daten.
Methoden wie filter, map, flatMap und collect machen den Code kürzer und lesbarer.
Bei einfachen Schleifen sind Streams übersichtlich.
Längere Stream-Ketten können jedoch schwerer zu lesen und zu verstehen sein.
