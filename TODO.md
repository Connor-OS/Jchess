TODO:

- [x] fen reader
- [ ] castling
- [ ] promotion
- [ ] en-pesant
- [ ] 50 move rule
  Halfmove Clock

The next field of the FEN code informs how many moves both players have made since the last pawn advance or piece capture—known by chess programmers as the number of halfmoves. This field is useful to enforce the 50-move draw rule. When this counter reaches 100 (allowing each player to make 50 moves), the game ends in a draw.