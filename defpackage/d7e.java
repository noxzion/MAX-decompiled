package defpackage;

/* loaded from: classes2.dex */
public interface d7e {
    default void a() {
        s16 onRequestInterceptTouchEvent = getOnRequestInterceptTouchEvent();
        if (onRequestInterceptTouchEvent != null) {
            onRequestInterceptTouchEvent.invoke();
        }
    }

    s16 getOnRequestInterceptTouchEvent();

    u16 getOnTouch();

    void setOnRequestInterceptTouchEvent(s16 s16Var);

    void setOnTouch(u16 u16Var);
}
