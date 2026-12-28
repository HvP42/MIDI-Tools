# What is it
Simple Java based tool that reads blueline patch bank data and outputs the data in csv format.

Can be used to see which sounds (their numbers) were selected for the channels:

1(Discant1), 2(chords), 3 (Bass1), 4 (Bass2), 5 (Discant2/Hi), 6 (Discant3/Lo), 10 (Drums), 12 (Sample), 13 (Discant4/Split Channel) 

of each patch key (the white ones on a piano accordion) and how the patch was named.
i used it to print me a table to lookup the sounds i prepared.

## Example
```
java de.vanpeeheinz.midi.blueline.reader.CreateCommaSeparatedList myPatchbank.bnk

Tastennummer, Note, Bezeichnung, Details
0, F4, Sample On   , -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128
1, G4, Sample Off  , -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128; -1/-128
2, A4, Bugari Clari, 40/59; 41/71; 41/62; 41/53; 40/58; 40/55; 0/13; 44/3; -1/-128
3, H4, Bugari 888  , 40/57; 41/71; 41/62; 41/54; 40/52; 40/60; 0/13; 44/3; -1/-128
4, C5, Bugari Full , 40/55; 41/73; 41/64; 41/63; 40/60; 40/59; 0/13; 44/3; -1/-128
5, D5, Bugari Organ, 40/53; 41/73; 41/53; 41/60; 40/51; 40/57; 0/13; 44/3; -1/-128
6, E5, Bugari MS   , 40/54; 41/71; 41/62; -1/-128; 40/58; 40/55; 0/13; 44/3; -1/-128
7, F5, Enter Midi  , 40/52; 41/72; 41/62; -1/-128; -1/-128; -1/-128; -1/-128; 44/3; -1/-128
8, G5, Tango       , 40/16; 41/92; 41/90; -1/-128; -1/-128; -1/-128; 0/13; 44/5; -1/-128
...
```
