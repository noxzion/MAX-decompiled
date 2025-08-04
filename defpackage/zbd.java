package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zbd implements zqe {
    public final /* synthetic */ cre a;
    public final /* synthetic */ List b;
    public final /* synthetic */ cre c;
    public final /* synthetic */ List d;
    public final /* synthetic */ cre e;
    public final /* synthetic */ List f;

    public zbd(cre creVar, ArrayList arrayList, cre creVar2, ArrayList arrayList2, cre creVar3, ArrayList arrayList3) {
        this.a = creVar;
        this.b = arrayList;
        this.c = creVar2;
        this.d = arrayList2;
        this.e = creVar3;
        this.f = arrayList3;
    }

    @Override // defpackage.zqe
    public final void a(cre creVar) {
        List list;
        List list2;
        List list3;
        cre creVar2 = this.a;
        if (creVar2 != null && (list3 = this.b) != null) {
            swb.K(creVar2, list3, null);
        }
        cre creVar3 = this.c;
        if (creVar3 != null && (list2 = this.d) != null) {
            swb.K(creVar3, list2, null);
        }
        cre creVar4 = this.e;
        if (creVar4 == null || (list = this.f) == null) {
            return;
        }
        swb.K(creVar4, list, null);
    }

    @Override // defpackage.zqe
    public final void b() {
    }

    @Override // defpackage.zqe
    public final void c(cre creVar) {
    }

    @Override // defpackage.zqe
    public final void f() {
    }

    @Override // defpackage.zqe
    public final void g(cre creVar) {
    }
}
