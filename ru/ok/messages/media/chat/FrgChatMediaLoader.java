package ru.ok.messages.media.chat;

import android.os.Bundle;
import defpackage.bd2;
import defpackage.kg8;
import defpackage.udd;
import defpackage.xm8;
import defpackage.zc2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ru.ok.messages.views.fragments.base.FrgBaseNonUi;

/* loaded from: classes2.dex */
public class FrgChatMediaLoader extends FrgBaseNonUi {
    public bd2 F1;

    public static ArrayList s1(List list, HashSet hashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xm8 xm8Var = (xm8) it.next();
            int i = 0;
            while (true) {
                if (i >= xm8Var.a.D0.v()) {
                    break;
                }
                if (hashSet.contains(xm8Var.a.D0.u(i).a)) {
                    arrayList.add(xm8Var);
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBaseNonUi, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        long j = this.Z.getLong("ru.ok.tamtam.extra.CHAT_ID");
        HashSet hashSet = new HashSet(this.Z.getIntegerArrayList("ru.ok.tamtam.extra.TYPES"));
        boolean z = this.Z.getBoolean("ru.ok.tamtam.extra.DESC_ORDER");
        long j2 = this.Z.getLong("ru.ok.tamtam.extra.INITIAL_MESSAGE_ID", -1L);
        zc2 zc2Var = (zc2) this.u1.getAccessor().c(zc2.class);
        Long lValueOf = Long.valueOf(j2);
        zc2Var.getClass();
        bd2 bd2Var = new bd2(j, lValueOf, z, hashSet, zc2Var.d, zc2Var.e, zc2Var.f, zc2Var.g, zc2Var.h, zc2Var.i, zc2Var.a, zc2Var.b, zc2Var.c);
        this.F1 = bd2Var;
        bd2Var.p.d(bd2Var);
        if (hashSet.equals(kg8.d)) {
            bd2 bd2Var2 = this.F1;
            if (bd2Var2.k) {
                return;
            }
            udd.q("bd2", "load: start");
            bd2Var2.d.clear();
            bd2Var2.b(false);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        bd2 bd2Var = this.F1;
        bd2Var.p.f(bd2Var);
        super.z0();
    }
}
