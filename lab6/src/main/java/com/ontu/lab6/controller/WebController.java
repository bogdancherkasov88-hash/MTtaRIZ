package com.ontu.lab6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class WebController 
{
    private String[][] board;
    private String currentPlayer;
    private String gameStatus;

    public WebController() 
    {
        resetGame();
    }

    private void resetGame() 
    {
        board = new String[][]
        {
            {"-", "-", "-"},
            {"-", "-", "-"},
            {"-", "-", "-"}
        };
        currentPlayer = "X";
        gameStatus = "playing";
    }

    @GetMapping(value = "/index")
    public String index(Model model) 
    {
        
        model.addAttribute("board", board);
        model.addAttribute("currentPlayer", currentPlayer);
        model.addAttribute("gameStatus", gameStatus);

        return "index";
    }

    @GetMapping(value = "/move")
    public String makeMove(@RequestParam("row") int row,@RequestParam("col") int col) 
    {
        if (board[row][col].equals("-")) 
        {
            board[row][col] = currentPlayer;
            if (checkWin(currentPlayer)) 
            {
                gameStatus = currentPlayer + " win";
            } 
            else if (isBoardFull()) 
            {
                gameStatus = "draw";
            } 
            else 
            {
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }
        }
        return "redirect:/index";
    }

    @GetMapping(value = "/reset")
    public String reset() 
    {
        resetGame();
        return "redirect:/index";
    }
    private boolean checkWin(String player) 
    {
        int size = 3;

        for (int i = 0; i < size; i++) 
        {
            int rowCount = 0;
            int colCount = 0;
            for (int j = 0; j < size; j++) {
                if (board[i][j].equals(player))
                {
                    rowCount++;
                }
                if (board[j][i].equals(player)) 
                {
                    colCount++;
                }
            }
            if (rowCount == size || colCount == size) 
            {
                return true;
            }
        }

        int mainCount = 0;
        int mirrorCount = 0;
        for (int i = 0; i < size; i++) 
        {
            if (board[i][i].equals(player)) 
            {
                mainCount++;
            }
            if (board[i][size - 1 - i].equals(player)) 
            {
                mirrorCount++;
            }
        }
        if (mainCount == size || mirrorCount == size) 
        {
            return true;
        }

        return false;
    }
    private boolean isBoardFull() 
    {
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 3; j++) 
            {
                if (board[i][j].equals("-")) 
                {
                    return false;
                }
            }
        }
        return true; 
    }
}