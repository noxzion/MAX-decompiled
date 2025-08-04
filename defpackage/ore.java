package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class ore extends Thread {
    public final /* synthetic */ a4d a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ore(a4d a4dVar, Context context, String str, long j) {
        super("TransmuxTranscodeHelper:Mp4Info");
        this.a = a4dVar;
        this.b = context;
        this.c = str;
        this.o = j;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        a4d a4dVar = this.a;
        try {
            a4dVar.l(t79.a(this.b, this.o, this.c));
        } catch (Exception e) {
            a4dVar.m(e);
        }
    }
}
