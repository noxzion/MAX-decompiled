package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class tue implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ File b;
    public final /* synthetic */ be5 c;
    public final /* synthetic */ uue o;

    public tue(uue uueVar, boolean z, File file, be5 be5Var) {
        this.o = uueVar;
        this.a = z;
        this.b = file;
        this.c = be5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        be5 be5Var = this.c;
        uue uueVar = this.o;
        boolean z = this.a;
        try {
            if (z) {
                try {
                    t7e.c(uueVar.a);
                } catch (Throwable th) {
                    Objects.toString(uueVar.a);
                    be5Var.close();
                    throw th;
                }
            }
            uue.i(this.b, (byte) 1, z);
            Objects.toString(uueVar.a);
            be5Var.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
