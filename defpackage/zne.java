package defpackage;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class zne {
    public final String a;
    public final f2b b;
    public volatile boolean c;
    public final Context d;
    public final t97 e = ez3.O(2, new yne(this, 1));
    public final t97 f = ez3.O(2, new yne(this, 0));
    public final mv4 g = new mv4(25);
    public final fzd h;
    public final w4g i;
    public final vbe j;
    public final v2b k;

    public zne(Context context, final String str, f2b f2bVar) {
        this.a = str;
        this.b = f2bVar;
        this.d = context.getApplicationContext();
        this.h = new fzd(context, str);
        this.i = new w4g(context, str);
        vbe vbeVar = new vbe();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        vbeVar.a = Executors.newCachedThreadPool(new ThreadFactory() { // from class: une
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "tracer-io-" + str + '-' + atomicInteger.getAndIncrement());
            }
        });
        this.j = vbeVar;
        this.k = new v2b(context, str, false, 11);
    }

    public final boe a() {
        return (boe) this.e.getValue();
    }

    public final void b(String str, String str2) {
        if (this.c) {
            return;
        }
        mv4 mv4Var = this.g;
        mv4Var.getClass();
        String strY0 = h0e.y0(31, str);
        String strY02 = h0e.y0(31, str2);
        synchronized (((ConcurrentHashMap) mv4Var.b)) {
            String str3 = (String) ((ConcurrentHashMap) mv4Var.b).remove(strY0);
            ((ConcurrentHashMap) mv4Var.b).put(strY0, strY02);
            if (str3 == null && ((ConcurrentHashMap) mv4Var.b).size() > 30) {
                ((ConcurrentHashMap) mv4Var.b).entrySet().iterator().remove();
            }
        }
    }
}
