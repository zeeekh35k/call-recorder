package com.zeeekh35k.callrecorder;

interface ILogCallback {
    void onLogEvent(String level, String tag, String message, String throwableStackTrace);
}