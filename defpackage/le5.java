package defpackage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class le5 {
    public final int a;
    public final ou3 b;
    public final int c;
    public final p7c d;
    public final p7c e;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public qod j;
    public final String f = le5.class.getName();
    public final h37 k = lp.a();
    public final tc9 l = uc9.a();
    public final hcd m = icd.b(0, 0, 0, 7);

    public le5(zu4 zu4Var, int i, ou3 ou3Var, int i2, p7c p7cVar, p7c p7cVar2) {
        this.a = i;
        this.b = ou3Var;
        this.c = i2;
        this.d = p7cVar;
        this.e = p7cVar2;
        final int i3 = 0;
        this.g = ez3.O(2, new ce5(0, zu4Var));
        this.h = ez3.O(2, new s16(this) { // from class: de5
            public final /* synthetic */ le5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() throws IOException {
                switch (i3) {
                    case 0:
                        File file = new File(le5.d((String) this.b.g.getValue(), false));
                        xie.k(file);
                        return file;
                    default:
                        return new File(le5.d((String) this.b.g.getValue(), true));
                }
            }
        });
        final int i4 = 1;
        this.i = ez3.O(2, new s16(this) { // from class: de5
            public final /* synthetic */ le5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() throws IOException {
                switch (i4) {
                    case 0:
                        File file = new File(le5.d((String) this.b.g.getValue(), false));
                        xie.k(file);
                        return file;
                    default:
                        return new File(le5.d((String) this.b.g.getValue(), true));
                }
            }
        });
        this.j = xs7.E(ou3Var, null, null, new je5(this, null, null), 3);
    }

    public static final void a(le5 le5Var, Collection collection) throws IOException {
        le5Var.getClass();
        collection.size();
        if (!(!collection.isEmpty())) {
            return;
        }
        xie.k(le5Var.c());
        FileWriter fileWriter = new FileWriter(le5Var.c(), true);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            try {
                PrintWriter printWriter = new PrintWriter(bufferedWriter);
                try {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        printWriter.println((String) it.next());
                    }
                    if (le5Var.c().length() / LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY > le5Var.a) {
                        try {
                            if (le5Var.c().renameTo((File) le5Var.i.getValue())) {
                                xie.k(le5Var.c());
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    urd.l(printWriter, null);
                    urd.l(bufferedWriter, null);
                    urd.l(fileWriter, null);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                urd.l(fileWriter, th);
                throw th2;
            }
        }
    }

    public static String d(String str, boolean z) {
        return hr1.g(str, z ? ".1.log" : ".log");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(1:(1:(1:(6:13|53|14|46|47|48)(2:18|19))(7:20|56|21|34|39|(1:42)|(1:44)(4:45|46|47|48)))(1:26))(2:27|(1:29))|51|30|(1:32)(5:33|34|39|(0)|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        r2 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v13, types: [qc9] */
    /* JADX WARN: Type inference failed for: r8v15, types: [qc9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le5.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final File c() {
        return (File) this.h.getValue();
    }
}
