package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public final class pt4 {
    public static final Object o = new Object();
    public static volatile pt4 p;
    public final ReentrantReadWriteLock a;
    public final bs b;
    public volatile int c;
    public final Handler d;
    public final lt4 e;
    public final ot4 f;
    public final qr4 g;
    public final boolean h;
    public final boolean i;
    public final int[] j;
    public final boolean k;
    public final int l;
    public final int m;
    public final w74 n;

    public pt4(tt5 tt5Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        this.h = tt5Var.b;
        this.i = tt5Var.c;
        this.j = tt5Var.d;
        this.k = tt5Var.f;
        this.l = -16711936;
        ot4 ot4Var = tt5Var.a;
        this.f = ot4Var;
        int i = tt5Var.g;
        this.m = i;
        this.n = tt5Var.h;
        this.d = new Handler(Looper.getMainLooper());
        bs bsVar = new bs(0);
        this.b = bsVar;
        this.g = new qr4(10);
        bs bsVar2 = tt5Var.e;
        if (bsVar2 != null && !bsVar2.isEmpty()) {
            bsVar.addAll(tt5Var.e);
        }
        lt4 lt4Var = new lt4(this);
        this.e = lt4Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                ot4Var.c(new kt4(lt4Var));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static pt4 a() {
        pt4 pt4Var;
        synchronized (o) {
            pt4Var = p;
            e07.p("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", pt4Var != null);
        }
        return pt4Var;
    }

    public static void c(tt5 tt5Var) {
        if (p == null) {
            synchronized (o) {
                try {
                    if (p == null) {
                        p = new pt4(tt5Var);
                    }
                } finally {
                }
            }
        }
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void d() {
        e07.p("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.m == 1);
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            lt4 lt4Var = this.e;
            pt4 pt4Var = (pt4) lt4Var.a;
            try {
                pt4Var.f.c(new kt4(lt4Var));
            } catch (Throwable th) {
                pt4Var.e(th);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new fo(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new fo(arrayList, this.c, (Throwable) null));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence g(int i, int i2, CharSequence charSequence, int i3, int i4) {
        boolean z;
        e07.p("Not initialized yet", b() == 1);
        if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("maxEmojiCount cannot be negative");
        }
        e07.j("start should be <= than end", i <= i2);
        if (charSequence == null) {
            return null;
        }
        e07.j("start should be < than charSequence length", i <= charSequence.length());
        e07.j("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        if (i4 != 1) {
            z = i4 != 2 ? this.h : false;
        } else {
            z = true;
        }
        return this.e.c(charSequence, i, i2, i3, z);
    }

    public final CharSequence h(CharSequence charSequence) {
        return g(0, charSequence == null ? 0 : charSequence.length(), charSequence, Integer.MAX_VALUE, 0);
    }

    public final void i(nt4 nt4Var) {
        e07.o(nt4Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new fo(Arrays.asList(nt4Var), this.c, (Throwable) null));
            } else {
                this.b.add(nt4Var);
            }
            this.a.writeLock().unlock();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }
}
