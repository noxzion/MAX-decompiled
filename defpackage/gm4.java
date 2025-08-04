package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class gm4 {
    public static final /* synthetic */ k77[] f;
    public static final String g;
    public final qmc a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final AtomicBoolean e = new AtomicBoolean();

    static {
        khb khbVar = new khb(gm4.class, "authStorage", "getAuthStorage()Lru/ok/tamtam/AuthStorage;", 0);
        n7c n7cVar = m7c.a;
        f = new k77[]{khbVar, wn6.e(n7cVar, gm4.class, "fileAttachUploader", "getFileAttachUploader()Lru/ok/tamtam/FileAttachUploader;", 0), wn6.f(gm4.class, "draftUploadsRepository", "getDraftUploadsRepository()Lru/ok/tamtam/upload/drafts/DraftUploadsRepository;", 0, n7cVar)};
        g = gm4.class.getName();
    }

    public gm4(qmc qmcVar, nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3) {
        this.a = qmcVar;
        this.b = nj4Var2;
        this.c = nj4Var;
        this.d = nj4Var3;
    }
}
