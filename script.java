* {
    box-sizing: border-box;
    margin: 0;
    padding: 0;
}

html,
body {
    width: 100%;
    height: 100%;
    overflow: hidden;

    font-family: Arial, sans-serif;

    background: #000;

    user-select: none;

    touch-action: none;
}

#game {
    position: fixed;
    inset: 0;
}

canvas {
    display: block;
}


/* HUD */

#hud {
    position: fixed;

    top: 12px;
    left: 0;
    right: 0;

    z-index: 20;

    display: flex;
    justify-content: center;

    gap: 8px;
}

.hudBox {
    min-width: 75px;

    padding: 6px 10px;

    text-align: center;

    color: white;

    background: rgba(0,0,0,.55);

    border: 1px solid rgba(255,255,255,.25);

    border-radius: 12px;
}

.hudBox small {
    display: block;

    font-size: 9px;

    opacity: .8;
}

.hudBox b {
    display: block;

    font-size: 20px;
}


/* PAUSE */

#pauseBtn {
    position: fixed;

    top: 10px;
    right: 12px;

    z-index: 30;

    width: 46px;
    height: 46px;

    padding: 0;

    color: white;

    background: rgba(0,0,0,.65);

    border: 1px solid rgba(255,255,255,.3);

    border-radius: 12px;

    box-shadow: none;
}


/* POWER */

#powerHud {
    position: fixed;

    top: 68px;
    left: 10px;

    z-index: 20;

    display: flex;

    gap: 5px;
}

#powerHud span {
    padding: 6px 8px;

    color: white;

    background: rgba(0,0,0,.55);

    border-radius: 8px;

    font-size: 12px;
}


/* MESSAGE */

#message {
    position: fixed;

    top: 25%;
    left: 50%;

    transform: translateX(-50%);

    z-index: 40;

    color: white;

    font-size: 30px;

    font-weight: bold;

    text-shadow: 3px 3px 5px #000;

    pointer-events: none;
}


/* SCREENS */

.screen {
    position: fixed;

    inset: 0;

    z-index: 100;

    display: flex;

    justify-content: center;

    align-items: center;

    background: rgba(0,0,0,.2);
}

.hidden {
    display: none !important;
}


/* PANEL */

.panel {
    width: min(92%,460px);

    max-height: 92vh;

    overflow-y: auto;

    padding: 25px;

    text-align: center;

    color: white;

    background: rgba(0,0,0,.87);

    border: 2px solid rgba(255,255,255,.18);

    border-radius: 24px;

    box-shadow:
        0 20px 70px
        rgba(0,0,0,.7);
}

.panel h1 {
    margin-bottom: 8px;

    color: #ffe21c;

    font-size: 36px;

    text-shadow:
        3px 3px 5px #5c4300;
}

.panel h2 {
    color: #ffe21c;

    font-size: 32px;

    margin-bottom: 10px;
}

.panel p {
    margin: 8px 0;
}

.subtitle {
    color: #ddd;

    margin-bottom: 15px !important;
}


/* BUTTON */

button {
    width: 100%;

    margin-top: 9px;

    padding: 13px;

    border: 0;

    border-radius: 12px;

    color: #111;

    background:
        linear-gradient(
            #fff45b,
            #ff9700
        );

    font-size: 16px;

    font-weight: bold;

    cursor: pointer;

    box-shadow:
        0 4px 0 #8a5000;
}

button:active {
    transform: translateY(3px);

    box-shadow:
        0 1px 0 #8a5000;
}


/* DIFFICULTY */

.difficulty {
    margin-top: 13px;

    padding: 12px;

    background:
        rgba(255,255,255,.07);

    border-radius: 14px;
}

.difficulty h3 {
    margin-bottom: 8px;
}

.difficultyBtn {
    width: 31%;

    margin: 2px 1%;

    padding: 9px 2px;

    font-size: 11px;

    background:
        linear-gradient(
            #fff,
            #bbb
        );

    box-shadow:
        0 3px #555;
}

#modeText {
    color: #ffe21c;

    font-weight: bold;
}


/* BIRD COLORS */

.birdGrid {
    display: grid;

    grid-template-columns:
        repeat(3,1fr);

    gap: 8px;

    margin-top: 15px;
}

.colorBtn {
    height: 60px;

    padding: 0;

    margin: 0;

    font-size: 28px;
}


/* MISSIONS */

.mission {
    margin: 9px 0;

    padding: 12px;

    text-align: left;

    background:
        rgba(255,255,255,.08);

    border-radius: 10px;
}

.mission span {
    color: #ffe21c;

    font-weight: bold;
}


/* SETTINGS */

.setting {
    display: flex;

    justify-content: space-between;

    align-items: center;

    padding: 15px 5px;

    border-bottom:
        1px solid
        rgba(255,255,255,.15);
}

.setting input {
    width: 22px;

    height: 22px;
}


/* HELP */

.help {
    margin-top: 16px !important;

    color: #aaa;

    font-size: 11px;
}


/* MOBILE */

@media(max-width:600px) {

    .hudBox {
        min-width: 58px;

        padding: 5px;
    }

    .hudBox b {
        font-size: 17px;
    }

    .panel {
        padding: 20px;
    }

    .panel h1 {
        font-size: 30px;
    }

}