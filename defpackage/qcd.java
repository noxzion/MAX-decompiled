package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class qcd {
    public final Context a;
    public final r7e b = new r7e(new vfc(25));
    public final pcd c;

    /* JADX WARN: Type inference failed for: r2v2, types: [pcd] */
    public qcd(Context context, final r7e r7eVar) {
        this.a = context;
        this.c = new we5() { // from class: pcd
            @Override // defpackage.we5
            public final ju3 a() {
                return ((n3a) ((pae) r7eVar.getValue())).b();
            }
        };
    }
}
