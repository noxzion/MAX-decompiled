package defpackage;

import java.util.Date;

/* loaded from: classes2.dex */
public interface knc {
    public static final jnc a = jnc.a;

    default String a() {
        Date date = new Date();
        ((zd) this).e.getClass();
        return wn6.i("MOV_", ka7.a(date), ".mp4");
    }

    default String b(boolean z) {
        Date date = new Date();
        ((zd) this).e.getClass();
        return me4.j("IMG_", ka7.a(date), ".", z ? "gif" : "jpg");
    }
}
