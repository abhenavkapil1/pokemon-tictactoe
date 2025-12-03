//Name: Abhenav Kapil
//Date: April 5, 2024
//Purpose: Code - Quiz Tic Tac Toe Game 
//Theme: Squirtle VS. Charmander - Pokemon 

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.applet.Applet;
import javax.swing.JOptionPane;

public class KapilAbhenavTicTacToe extends Applet implements ActionListener
{
    //For screens
    Panel p_card;
    Panel card1, card2, card3, card4;
    CardLayout cdLayout = new CardLayout ();

    //For Reset Button
    JButton reset;

    //Game screen
    JLabel turnPic;
    JButton a, b, c, d, ee, f, g, h, i;
    char board[] [] = {{'b', 'b', 'b'}, {'b', 'b', 'b'}, {'b', 'b', 'b'}};
    char turn = 'x';
    JTextField choice, name, first;

    //Formatting
    Color backgroundColour = Color.white;
    Color buttonColour = Color.darkGray;
    Color buttonText = Color.white;
    Color titleColour = Color.black;
    Font titleFont = new Font ("Arial", Font.PLAIN, 30);
    Font promptFont = new Font ("Arial", Font.PLAIN, 20);
    Dimension boardSquare = new Dimension (100, 100);


    public void init ()  //What's in the game/ screens:
    {
	// can be placed to avoid the screen to be shown while running the code.
	p_card = new Panel ();
	p_card.setLayout (cdLayout);
	opening ();
	instructions ();
	checkin ();
	gameScreen ();
	resize (450, 590);
	setLayout (new BorderLayout ());
	add ("Center", p_card);
    }


    // Screens Code START ----------------------------------------------
    public void opening ()  //Opening Screen - First Screen
    {
	card1 = new Panel ();
	card1.setLayout (null); // to set bounds
	card1.setBackground (new Color (50, 50, 129));

	//next button
	JButton next = new JButton ("Click To Play  >");
	next.setFont (new Font ("Arial", Font.BOLD, 16)); // Custom font
	next.setPreferredSize (new Dimension (300, 50));
	next.setActionCommand ("2");
	next.addActionListener (this);
	next.setBackground (Color.darkGray);
	buttonText = Color.white;
	next.setForeground (Color.WHITE);
	next.setBounds (120, 470, 230, 28); // Set bounds for button
	next.setFocusPainted (false); // Remove focus border
	next.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2)); // Custom border

	//welcome image on the first screen
	JLabel welcome = new JLabel (createImageIcon ("WelcomeScreen.png"));
	welcome.setBounds (-350, -10, 1150, 600);
	welcome.setForeground (new Color (255, 255, 102));

	card1.add (next);
	card1.add (welcome);
	p_card.add ("1", card1);
    }


    public void instructions ()  //Introduction Screen - 2nd Screen
    {
	card2 = new Panel ();
	card2.setLayout (null); // to setbounds
	card2.setBackground (new Color (255, 204, 204));

	//back button
	JButton back = new JButton ("<  Back");
	back.setFont (new Font ("Arial", Font.BOLD, 12));
	back.setPreferredSize (new Dimension (300, 50));
	back.setActionCommand ("1");
	back.addActionListener (this);
	back.setBackground (new Color (238, 46, 5));
	back.setForeground (Color.WHITE);
	back.setBounds (50, 515, 120, 20);
	back.setForeground (Color.WHITE);
	back.setFocusPainted (false);
	back.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));

	//creator button
	JButton creator = new JButton ("Creator SD  >");
	creator.setFont (new Font ("Arial", Font.BOLD, 12));
	creator.setPreferredSize (new Dimension (300, 50));
	creator.setActionCommand ("6");
	creator.addActionListener (this);
	creator.setBackground (new Color (238, 46, 5));
	creator.setForeground (Color.WHITE);
	creator.setBounds (280, 515, 120, 20);
	creator.setForeground (Color.WHITE);
	creator.setFocusPainted (false);
	creator.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));

	// game button
	JButton game = new JButton (" Skip To Game >");
	game.setFont (new Font ("Arial", Font.BOLD, 15));
	game.setPreferredSize (new Dimension (300, 50));
	game.setActionCommand ("4");
	game.addActionListener (this);
	game.setBackground (Color.darkGray);
	game.setForeground (Color.WHITE);
	game.setBounds (230, 550, 170, 30);
	game.setForeground (Color.WHITE);
	game.setFocusPainted (false);
	game.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));

	//not actually a settings button but just named settings is really the checkin quiz page button
	JButton settings = new JButton ("Check-In Quiz >");
	settings.setFont (new Font ("Arial", Font.BOLD, 15));
	settings.setPreferredSize (new Dimension (300, 50));
	settings.setActionCommand ("3");
	settings.addActionListener (this);
	settings.setBackground (Color.darkGray);
	settings.setForeground (Color.WHITE);
	settings.setBounds (50, 550, 170, 30);
	settings.setForeground (Color.WHITE);
	settings.setFocusPainted (false);
	settings.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));

	//image displaying all the instructions
	JLabel instructionsScreen = new JLabel (createImageIcon ("InstructionsScreen.png"));
	instructionsScreen.setBounds (-350, -30, 1150, 600);
	instructionsScreen.setForeground (new Color (255, 255, 102));

	card2.add (back);
	card2.add (settings);
	card2.add (game);
	card2.add (creator);
	card2.add (instructionsScreen);
	p_card.add ("2", card2);
    }


    public boolean askPractiseMathQuestion ()  // Practise Questions Code
    {
	//Check in before entering the game, NOT the main method that acutually is Quiz-TicTacToe. <- NOT
	//Called before as it is needed in the next method
	//Using Text Field instead of multiple choice
	int num1 = (int) (Math.random () * 12) + 2; // Ensure num1 is not zero
	int num2 = (int) (Math.random () * 4) + 2; // Ensure num2 is not zero

	int correctAnswer = num1 * num2;

	//Display the question and get the user's input
	String question = "What is " + correctAnswer + " � " + num2 + "?";
	String userAnswer = JOptionPane.showInputDialog (null, question, "Question", JOptionPane.QUESTION_MESSAGE);

	try
	{
	    int answer = Integer.parseInt (userAnswer);
	    return answer == num1;
	}
	catch (NumberFormatException e)
	{
	    //Handle invalid input (non-integer or cancel)
	    return false;
	}
    }


    public void checkin ()  //Check-In Quiz Screen
    {
	card3 = new Panel ();
	card3.setLayout (null);
	card3.setBackground (new Color (255, 204, 204));

	JLabel math = new JLabel (createImageIcon ("math.png"));
	math.setBounds (-350, -180, 1150, 990);
	math.setForeground (new Color (255, 255, 102));

	JButton startPractice = new JButton ("Quiz  >");
	startPractice.setActionCommand ("5");
	startPractice.addActionListener (this);
	startPractice.setPreferredSize (new Dimension (300, 50));
	startPractice.setForeground (buttonText);
	startPractice.setBackground (new Color (50, 50, 50));
	startPractice.setFocusPainted (false);
	startPractice.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	startPractice.setFont (new Font ("Arial", Font.BOLD, 16));
	startPractice.setBounds (75, 210, 300, 50);

	JButton entrance = new JButton ("Skip to the game  >");
	entrance.setActionCommand ("4");
	entrance.addActionListener (this);
	entrance.setPreferredSize (new Dimension (300, 50));
	entrance.setBackground (new Color (50, 50, 50));
	entrance.setForeground (Color.WHITE);
	entrance.setFocusPainted (false);
	entrance.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	entrance.setFont (new Font ("Arial", Font.BOLD, 16));
	entrance.setBounds (75, 285, 300, 50);

	card3.add (startPractice);
	card3.add (entrance);
	p_card.add ("3", card3);
	card3.add (math);
    }


    public void gameScreen ()  //The actual game screen itself - The final screen
    {
	card4 = new Panel ();
	card4.setBackground (new Color (255, 204, 204));

	JLabel title = new JLabel ("(Tic)� - {Tac} + To3�");
	title.setFont (titleFont);
	title.setForeground (titleColour);

	Panel p = new Panel ();
	JLabel curturn = new JLabel ("Current Turn:");
	curturn.setFont (promptFont);
	turnPic = new JLabel (createImageIcon ("xturn.png"));
	curturn.setBounds (0, 0, 200, 28);
	turnPic.setBounds (200, 0, 28, 28);
	p.add (curturn);
	p.add (turnPic);
	card4.add (p);

	//Grid
	Panel p2 = new Panel (new GridLayout (3, 3));
	p2.setBackground (backgroundColour);
	p2.setBounds (300, 100, 400, 350);
	a = new JButton (createImageIcon ("b.png"));
	a.setActionCommand ("a");
	a.setBackground (backgroundColour);
	a.setPreferredSize (boardSquare);
	a.addActionListener (this);
	p2.add (a);
	b = new JButton (createImageIcon ("b.png"));
	b.setActionCommand ("b");
	b.setBackground (backgroundColour);
	b.setPreferredSize (boardSquare);
	b.addActionListener (this);
	p2.add (b);
	c = new JButton (createImageIcon ("b.png"));
	c.setActionCommand ("c");
	c.setBackground (backgroundColour);
	c.setPreferredSize (boardSquare);
	c.addActionListener (this);
	p2.add (c);
	d = new JButton (createImageIcon ("b.png"));
	d.setActionCommand ("d");
	d.setBackground (backgroundColour);
	d.setPreferredSize (boardSquare);
	d.addActionListener (this);
	p2.add (d);
	ee = new JButton (createImageIcon ("b.png"));
	ee.setActionCommand ("ee");
	ee.setBackground (backgroundColour);
	ee.setPreferredSize (boardSquare);
	ee.addActionListener (this);
	p2.add (ee);
	f = new JButton (createImageIcon ("b.png"));
	f.setActionCommand ("f");
	f.setBackground (backgroundColour);
	f.setPreferredSize (boardSquare);
	f.addActionListener (this);
	p2.add (f);
	g = new JButton (createImageIcon ("b.png"));
	g.setActionCommand ("g");
	g.setBackground (backgroundColour);
	g.setPreferredSize (boardSquare);
	g.addActionListener (this);
	p2.add (g);
	h = new JButton (createImageIcon ("b.png"));
	h.setActionCommand ("h");
	h.setBackground (backgroundColour);
	h.setPreferredSize (boardSquare);
	h.addActionListener (this);
	p2.add (h);
	i = new JButton (createImageIcon ("b.png"));
	i.setActionCommand ("i");
	i.setBackground (backgroundColour);
	i.setPreferredSize (boardSquare);
	i.addActionListener (this);
	p2.add (i);

	// The buttons on the Game Screen
	Panel p3 = new Panel ();
	JButton reset = new JButton ("Reset");
	reset.addActionListener (this);
	reset.setActionCommand ("reset");
	reset.setPreferredSize (new Dimension (100, 30));
	reset.setBackground (buttonColour);
	reset.setForeground (buttonText);
	reset.setForeground (Color.WHITE);
	reset.setFocusPainted (false);
	reset.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	p3.add (reset);

	JButton instruct = new JButton ("Instructions");
	instruct.addActionListener (this);
	instruct.setActionCommand ("instruct");
	instruct.setPreferredSize (new Dimension (120, 30));
	instruct.setBackground (buttonColour);
	instruct.setForeground (buttonText);
	instruct.setForeground (Color.WHITE);
	instruct.setFocusPainted (false);
	instruct.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	instruct.setActionCommand ("2a");
	p3.add (instruct);

	JButton settings = new JButton ("Quit");
	settings.addActionListener (this);
	settings.setActionCommand ("settings");
	settings.setPreferredSize (new Dimension (100, 30));
	settings.setBackground (buttonColour);
	settings.setForeground (buttonText);
	settings.setForeground (Color.WHITE);
	settings.setFocusPainted (false);
	settings.setBorder (BorderFactory.createLineBorder (Color.WHITE, 2));
	p3.add (settings);

	card4.add (title);
	card4.add (p);
	card4.add (p2);
	card4.add (p3);
	card4.add (instruct);
	p_card.add ("4", card4);
    }


    // Screens Code END ----------------------------------------------




    public void reset ()
	/* In this modified method, it first checks if the board is already empty.If it is, it displays a message saying
	theboardisalreadyempty.Ifnot,itproceedswiththeconfirmationdialogtoresettheboard.This method
	alsoresetsthecoloursofthebuttonsaftertheyturnbacktonaormalaftergreen*/
    {
	boolean isEmpty = true;
	// Looping to see if the board is empt or not if it is empty a message is sent to the user
	for (int i = 0 ; i < 3 ; i++)
	{
	    for (int j = 0 ; j < 3 ; j++)
	    {
		if (board [i] [j] != 'b')
		{
		    isEmpty = false;
		    break;
		}
	    }
	    if (!isEmpty)
	    {
		break;
	    }
	}

	if (isEmpty) // if the board is empty
	{
	    JOptionPane.showMessageDialog (null, "Nothing to reset; The board is already empty.", "Empty Board", JOptionPane.INFORMATION_MESSAGE);
	    resetButtonColors (); // Reset the button colors
	    return;
	}

	int confirmReset = JOptionPane.showConfirmDialog (null, "Would you like to restart the game?", "Reset Board", JOptionPane.YES_NO_OPTION);
	// If the the users says the want to reset this is resettign the board:
	if (confirmReset == JOptionPane.YES_OPTION) // resettign the board
	{
	    board = new char[] []
	    {
		{
		    'b', 'b', 'b'
		}
		,
		{
		    'b', 'b', 'b'
		}
		,
		{
		    'b', 'b', 'b'
		}
	    }
	    ;

	    // Reset button icons and colors
	    a.setIcon (createImageIcon ("b.png"));
	    b.setIcon (createImageIcon ("b.png"));
	    c.setIcon (createImageIcon ("b.png"));
	    d.setIcon (createImageIcon ("b.png"));
	    ee.setIcon (createImageIcon ("b.png"));
	    f.setIcon (createImageIcon ("b.png"));
	    g.setIcon (createImageIcon ("b.png"));
	    h.setIcon (createImageIcon ("b.png"));
	    i.setIcon (createImageIcon ("b.png"));
	    resetButtonColors (); // Reset the button colors
	    turn = 'x';
	    turnPic.setIcon (createImageIcon ("xturn.png"));
	}
    }


    // Main Quiz TicTacToe Method STARTS ------------------
    public boolean askMultipleChoiceSolveForXQuestion ()  // Main game method asks the user a multiple chocie math question.
    {
	int commonFactor;
	int a; // Number a in the equation
	int b; // Number a in the equation

	do // genrates the numbers for the questions
	{
	    commonFactor = (int) (Math.random () * 6) + 2; // + 2 makes sure the question or answer are nto zeros
	    a = commonFactor * (int) (Math.random () * 12) + 2; // also makes sure the question does not have a zero in it as that would make it tooo easy
	    b = commonFactor * (int) (Math.random () * 4);
	}

	// loop that makes sure when b/a = 0
	while (a == 0 || b == 0 || b % a != 0);

	String question = "Solve for x:\n " + a + "x + " + b + " = 0\n "; // Questions displayed on the screen
	int correctAnswer = -b / a;

	// Generate multiple choice options
	int incorrectAnswer1 = correctAnswer - 4;
	int incorrectAnswer2 = correctAnswer + 5;
	int incorrectAnswer3 = correctAnswer - 7;
	int incorrectAnswer4 = correctAnswer + 9;

	// Create an array to hold the options
	String[] options = {
	    "a) " + incorrectAnswer1,
	    "b) " + incorrectAnswer2,
	    "c) " + correctAnswer,
	    "d) " + incorrectAnswer3,
	    "e) " + incorrectAnswer4,
	    "- Skip Turn"
	    };

	// Shuffle options from 'a' to 'e' (leave 'f' in place)
	for (int i = 0 ; i < 5 ; i++)
	{
	    int randomIndex = (int) (Math.random () * 5);
	    String temp = options [i];
	    options [i] = options [randomIndex];
	    options [randomIndex] = temp;
	}

	// Pop up with the questions and anwers to choose from:
	String selectedValue = (String) JOptionPane.showInputDialog (null,
		question, "Solve for x", JOptionPane.INFORMATION_MESSAGE, null,
		options, options [0]);

	if (selectedValue == null) // User clicks cancel.
	{
	    // if the user clicks cancel while teh question is being asked to place a plot on the grid:
	    JOptionPane.showMessageDialog (null, "You cannot cancel this operation.", "Invalid Action", JOptionPane.ERROR_MESSAGE);
	    JOptionPane.showMessageDialog (null, "It's now the next turn, as you have canceled your own's.", "Override", JOptionPane.INFORMATION_MESSAGE);
	    return false;
	}
	char userChoice = selectedValue.charAt (0);

	if (userChoice == '-') // If the user chooses to skip their turn:
	{
	    JOptionPane.showMessageDialog (null, "It's now the other user's turn.", "Turn Skipped", JOptionPane.INFORMATION_MESSAGE);
	    return false; // User chose to skip, return false (user answered incorrectly)
	}
	if (userChoice == 'c') // c) is always the right answer but when answering, the answers are shuffled everytime so its hard to notice.
	{
	    return true; // User answered correctly
	}
	// Display alert message for incorrect answer
	JOptionPane.showMessageDialog (null, "Your answer is incorrect.\n\nNext Turn > \nPress Enter or Ok to continue.", "Incorrect Answer", JOptionPane.ERROR_MESSAGE);
	return false; // User answered incorrectly
    }


    // Main Quiz TicTacToe Method ENDS ------------------



    public void flipTurn ()
	//Flips the current player's turn and updates the turn indicator icon.
	//If the current turn is 'x', it changes it to 'y', and vice versa.
    {
	if (turn == 'x')
	{
	    turn = 'y'; // Change the turn to 'y'
	    turnPic.setIcon (createImageIcon ("yturn.png")); // Update turn indicator to 'y'
	}
	else
	{
	    turn = 'x'; // Change the turn to 'x'
	    turnPic.setIcon (createImageIcon ("xturn.png")); // Update turn indicator to 'x'
	}
    }


    public void checkForTie ()  // Checks if the game is tied by looping throuh the board and seeing if the board is full.
    {
	boolean isTie = true;
	for (int i = 0 ; i < 3 ; i++)
	{
	    for (int j = 0 ; j < 3 ; j++)
	    {
		if (board [i] [j] == 'b')
		{
		    isTie = false;
		    break;
		}
	    }
	    if (!isTie)
		break;
	}

	// if the game is ties it makes this message pop up
	if (isTie)
	{
	    JOptionPane.showMessageDialog (null, "It's a tie! \nNobody wins.", "Tie Game", JOptionPane.INFORMATION_MESSAGE);
	    reset ();
	}
    }


    public void resetButtonColors ()  // Resets the buttons colours back to normal, called in the next method checkForWin
    {
	a.setBackground (backgroundColour);
	b.setBackground (backgroundColour);
	c.setBackground (backgroundColour);
	d.setBackground (backgroundColour);
	ee.setBackground (backgroundColour);
	f.setBackground (backgroundColour);
	g.setBackground (backgroundColour);
	h.setBackground (backgroundColour);
	i.setBackground (backgroundColour);
    }


    public void checkForWin ()  // Checks if a user has won also, changes colours
    {
	char winningPlayer = ' ';

	// Checks all the rows
	if (board [0] [0] == board [0] [1] && board [0] [1] == board [0] [2] && board [0] [0] != 'b')
	{
	    //Checking if it is a part of winning squares and making the sqaure green if so
	    winningPlayer = board [0] [0];
	    a.setBackground (Color.GREEN);
	    b.setBackground (Color.GREEN);
	    c.setBackground (Color.GREEN);
	}
	else if (board [1] [0] == board [1] [1] && board [1] [1] == board [1] [2] && board [1] [0] != 'b')
	{
	    winningPlayer = board [1] [0];
	    d.setBackground (Color.GREEN);
	    ee.setBackground (Color.GREEN);
	    f.setBackground (Color.GREEN);
	}
	else if (board [2] [0] == board [2] [1] && board [2] [1] == board [2] [2] && board [2] [0] != 'b')
	{
	    winningPlayer = board [2] [0];
	    g.setBackground (Color.GREEN);
	    h.setBackground (Color.GREEN);
	    i.setBackground (Color.GREEN);
	}
	else if (board [0] [0] == board [1] [0] && board [0] [0] == board [2] [0] && board [0] [0] != 'b')
	{
	    winningPlayer = board [0] [0];
	    a.setBackground (Color.GREEN);
	    d.setBackground (Color.GREEN);
	    g.setBackground (Color.GREEN);
	}
	else if (board [0] [1] == board [1] [1] && board [0] [1] == board [2] [1] && board [0] [1] != 'b')
	{
	    winningPlayer = board [0] [1];
	    b.setBackground (Color.GREEN);
	    ee.setBackground (Color.GREEN);
	    h.setBackground (Color.GREEN);
	}
	else if (board [0] [2] == board [1] [2] && board [0] [2] == board [2] [2] && board [0] [2] != 'b')
	{
	    winningPlayer = board [0] [2];
	    c.setBackground (Color.GREEN);
	    f.setBackground (Color.GREEN);
	    i.setBackground (Color.GREEN);
	}
	else if (board [0] [0] == board [1] [1] && board [0] [0] == board [2] [2] && board [0] [0] != 'b')
	{
	    winningPlayer = board [0] [0];
	    a.setBackground (Color.GREEN);
	    ee.setBackground (Color.GREEN);
	    i.setBackground (Color.GREEN);
	}
	else if (board [0] [2] == board [1] [1] && board [0] [2] == board [2] [0] && board [0] [2] != 'b')
	{
	    winningPlayer = board [0] [2];
	    c.setBackground (Color.GREEN);
	    ee.setBackground (Color.GREEN);
	    g.setBackground (Color.GREEN);
	}

	if (winningPlayer != ' ')
	{
	    JOptionPane.showMessageDialog (null, "Player " + winningPlayer + " has won! Congratulations!", "Winner!", JOptionPane.QUESTION_MESSAGE);
	    resetButtonColors (); // Reset the button colors
	    reset (); // Resets the board, by a dialoug box
	}
	else
	{
	    checkForTie (); // Checking incase the game is tied
	}
    }


    public void upDateSquare (int x, int y, JButton square)  // Updates the sqaure depding on the move made at the sqaure
    {
	if (board [x] [y] == 'b')
	{
	    board [x] [y] = turn;
	    square.setIcon (createImageIcon (turn + ".png"));
	    flipTurn ();
	    checkForWin ();
	}
	else
	{
	    // If the box is already eqquiped with another subject
	    JOptionPane.showMessageDialog (null, "This spot is already eqquiped. \nPlace your charcter at another spot.", "Can't place here.", JOptionPane.ERROR_MESSAGE);
	}
    }


    public void displayInstructions ()  // Displays the instrcuctions when the button is clicked and asks the use if they wanna go back to the screen
    {
	String instructions = "Check whose turn it is at the top.\nPlace your piece by clicking on a square.\n"
	    + "Try to get three of your pieces in a row.\nAlso, try to prevent your opponent from \ngetting 3 in a row!\n\nWould you like to see the instrcutions screen?";
	int confirmInstructions = JOptionPane.showConfirmDialog (null, instructions, "Game Instructions", JOptionPane.YES_NO_OPTION);

	if (confirmInstructions == JOptionPane.YES_OPTION)
	{
	    cdLayout.show (p_card, "2");
	}
    }



    // Main Game Code START--------------------------------------------------------------------------------
    public void showCard (String cardName)  //Shortcut method to call for:
    {
	cdLayout.show (p_card, cardName);
    }


    public void handleStartGame ()  //Asks the user if they would like to attempt a single question before starting the actual game if not the game screen.
    {
	int choice = JOptionPane.showConfirmDialog (null, "Would you like to do a practice question?", "Practice Question ?", JOptionPane.YES_NO_OPTION);
	if (choice == JOptionPane.YES_OPTION)
	{
	    boolean answeredCorrectly = askPractiseMathQuestion ();
	    if (!answeredCorrectly)
	    {
		handleIncorrectPracticeQuestion ();
	    }
	    else
	    {
		showCard ("4");
	    }
	}
	else
	{
	    showCard ("4");
	}
    }


    public void handleIncorrectPracticeQuestion ()  // If the user gets the single qeustion wrong
    {
	JOptionPane.showMessageDialog (null, "Incorrect answer. Please try again.\nIt is recommended to try the check-in quiz.\n\nYou will still be provided a chance to skip to the game screen.", "Incorrect Answer > Check-In Quiz", JOptionPane.ERROR_MESSAGE);
	int choice = JOptionPane.showConfirmDialog (null, "Would you like to skip to the game screen?", "Skip to Game Screen", JOptionPane.YES_NO_OPTION);
	if (choice == JOptionPane.YES_OPTION)
	{
	    showCard ("4");
	}
	else
	{
	    showCard ("2");
	}
    }


    // Dialogs Code START--------------
    public void showAboutDialog ()  // Message that pops up when the creator button is clicked
    {
	JOptionPane.showMessageDialog (null, "Made by Simrat Dhanota in 2023\n                         --\n  Game Base: Quiz Tic Tac Toe", "Creator", JOptionPane.INFORMATION_MESSAGE);
    }


    public void showSettingsDialog ()  //What happens when the user clicks the quit game button.   //Too many places to replace; hence why it is still called SettingsDialog
    {
	int confirm = JOptionPane.showConfirmDialog (null, "Are you sure you want to quit the game?\n*Your progress will be saved, as long as you don't close the app.*", "Confirm", JOptionPane.YES_NO_OPTION);
	if (confirm == JOptionPane.YES_OPTION)
	{
	    showCard ("1");
	}
    }


    public void showInstructionsDialog ()  //When the user clicks on the instructions button
    {
	int confirm = JOptionPane.showConfirmDialog (null, "Are you sure you want to go to the Instructions screen? Your game progress will not be saved.", "Confirm", JOptionPane.YES_NO_OPTION);
	if (confirm == JOptionPane.YES_OPTION)
	{
	    instructions (); // Goest to the instructions screen
	}
    }


    // Dialogs Code END-----------------


    public void handleGameButtonClick (String actionCommand)  // When the grid is interacted with to play the game:
    {
	if (askMultipleChoiceSolveForXQuestion ())
	{
	    if (actionCommand.equals ("a"))
	    {
		upDateSquare (0, 0, a);
	    }
	    else if (actionCommand.equals ("b"))
	    {
		upDateSquare (0, 1, b);
	    }
	    else if (actionCommand.equals ("c"))
	    {
		upDateSquare (0, 2, c);
	    }
	    else if (actionCommand.equals ("d"))
	    {
		upDateSquare (1, 0, d);
	    }
	    else if (actionCommand.equals ("ee"))
	    {
		upDateSquare (1, 1, ee);
	    }
	    else if (actionCommand.equals ("f"))
	    {
		upDateSquare (1, 2, f);
	    }
	    else if (actionCommand.equals ("g"))
	    {
		upDateSquare (2, 0, g);
	    }
	    else if (actionCommand.equals ("h"))
	    {
		upDateSquare (2, 1, h);
	    }
	    else if (actionCommand.equals ("i"))
	    {
		upDateSquare (2, 2, i);
	    }
	}
	else
	{
	    flipTurn ();
	}
    }


    public void handleCheckInQuestion ()  // Handels the dialogs of the Check-In Quiz
    {
	JOptionPane.showMessageDialog (null, "You will need to answer at least\n4 questions correctly to enter\nthe game as a check-in point.\nYou will not be let in without passing\nthis check-in.\nYou cannot cancel or close this operation.\nBoth players can answer 2 questions each.", "Check-In Question", JOptionPane.INFORMATION_MESSAGE);
	int correctAnswers = 0;
	for (int i = 0 ; i < 5 ; i++)
	{
	    boolean answeredCorrectly = false;
	    while (!answeredCorrectly)
	    {
		if (askPractiseMathQuestion ())
		{
		    correctAnswers++;
		    answeredCorrectly = true;
		}
		else
		{
		    JOptionPane.showMessageDialog (null, "Incorrect answer. Please try again.", "Incorrect Answer", JOptionPane.ERROR_MESSAGE);
		}
	    }
	}
	if (correctAnswers >= 4)
	{
	    JOptionPane.showMessageDialog (null, "Congratulations! You have passed the check-in quiz and entered the game.", "Welcome to the Game", JOptionPane.INFORMATION_MESSAGE);
	    showCard ("4");
	}
	else
	{
	    JOptionPane.showMessageDialog (null, "You need to answer at least 4 questions correctly to start the game.", "Incomplete Questions", JOptionPane.ERROR_MESSAGE);
	}
    }


    public void actionPerformed (ActionEvent e)  // This method handles actions performed when buttons are clicked.
    {
	// Check which button was clicked based on its action command
	if (e.getActionCommand ().equals ("1"))
	{
	    showCard ("1");
	}
	else if (e.getActionCommand ().equals ("2"))
	{
	    showCard ("2");
	}
	else if (e.getActionCommand ().equals ("2a"))
	{
	    displayInstructions ();
	}
	else if (e.getActionCommand ().equals ("3"))
	{
	    showCard ("3");
	}
	else if (e.getActionCommand ().equals ("4"))
	{
	    handleStartGame ();
	}
	else if (e.getActionCommand ().equals ("5"))
	{
	    handleCheckInQuestion ();
	}
	else if (e.getActionCommand ().equals ("6"))
	{
	    showAboutDialog ();
	}
	else if (e.getActionCommand ().equals ("reset"))
	{
	    reset ();
	}
	else if (e.getActionCommand ().equals ("settings"))
	{
	    showSettingsDialog ();
	}
	else if (e.getActionCommand ().equals ("instruct"))
	{
	    showInstructionsDialog ();
	}
	else
	{
	    handleGameButtonClick (e.getActionCommand ());
	}
    }


    // Main Game Code END--------------------------------------------------------------------------------


    protected static ImageIcon createImageIcon (String path)  // Images/ Folder realted default code:
    {
	java.net.URL imgURL = KapilAbhenavTicTacToe.class.getResource (path);
	if (imgURL != null)
	{
	    return new ImageIcon (imgURL);
	}
	else
	{
	    System.err.println ("Couldn't find file: " + path);
	    return null;
	}
    }
}
// All Code END-------------------------------------------------------------------------------------------------------------------------------------------
