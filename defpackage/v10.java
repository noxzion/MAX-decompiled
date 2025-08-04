package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.media.attaches.fragments.FrgAttachUnknown;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.media.attaches.fragments.FrgAttachView;

/* loaded from: classes2.dex */
public final class v10 extends fi5 {
    public final c i;
    public final ArrayList j;
    public final List k;
    public final Context l;
    public final boolean m;
    public final boolean n;
    public final HashMap o;
    public String p;
    public String q;

    public v10(vx5 vx5Var, List list, Context context, boolean z, boolean z2) {
        super(vx5Var);
        this.j = new ArrayList();
        this.o = new HashMap();
        this.i = vx5Var;
        this.k = list;
        this.l = context;
        this.m = z;
        this.n = z2;
    }

    @Override // defpackage.fi5, defpackage.tia
    public final void a(ViewGroup viewGroup, int i, a aVar) {
        super.a(viewGroup, i, aVar);
        yia yiaVarL = l(i);
        if (yiaVarL != null) {
            this.o.remove(((o10) yiaVarL.a).q);
        }
    }

    @Override // defpackage.tia
    public final int b() {
        return this.j.size();
    }

    @Override // defpackage.tia
    public final int c(a aVar) {
        if (!(aVar instanceof FrgAttachView)) {
            return -2;
        }
        int iIndexOf = this.j.indexOf(((FrgAttachView) aVar).H1.q);
        if (iIndexOf == -1) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // defpackage.fi5
    public final a g(int i) {
        String string;
        a frgAttachVideo;
        yia yiaVarL = l(i);
        Object obj = yiaVarL.a;
        o10 o10Var = (o10) obj;
        boolean z = o10Var.s;
        j10 j10Var = j10.c;
        Object obj2 = yiaVarL.b;
        if (z || !(o10Var.a == j10Var || ete.J(o10Var))) {
            o10 o10Var2 = (o10) obj;
            boolean z2 = o10Var2.s;
            j10 j10Var2 = j10.o;
            if (z2 || !(o10Var2.a == j10Var2 || ete.L(o10Var2))) {
                if (o10Var2.s) {
                    vl vlVar = vl.o;
                    int i2 = che.a;
                    j10 j10Var3 = o10Var2.a;
                    string = j10Var3 == j10Var2 ? vlVar.getString(cic.T) : j10Var3 == j10Var ? vlVar.getString(cic.S) : vlVar.getString(cic.R);
                } else {
                    string = this.l.getString(cic.d3);
                }
                FrgAttachUnknown frgAttachUnknown = new FrgAttachUnknown();
                Bundle bundleT1 = FrgAttachView.t1(o10Var2, (xm8) obj2, false, false, false);
                bundleT1.putString("ru.ok.tamtam.extra.TEXT", string);
                frgAttachUnknown.Y0(bundleT1);
                frgAttachVideo = frgAttachUnknown;
            } else {
                boolean zEquals = TextUtils.equals(o10Var2.q, this.q);
                if (zEquals) {
                    this.q = null;
                }
                Bundle bundleT12 = FrgAttachView.t1(o10Var2, (xm8) obj2, false, o10Var2.q.equals(this.p), false);
                bundleT12.putBoolean("ru.ok.tamtam.extra.PLAY_AT_START", zEquals);
                frgAttachVideo = new FrgAttachVideo();
                frgAttachVideo.Y0(bundleT12);
            }
        } else {
            o10 o10Var3 = (o10) obj;
            boolean zEquals2 = o10Var3.q.equals(this.p);
            Bundle bundleT13 = FrgAttachView.t1(o10Var3, (xm8) obj2, false, zEquals2, zEquals2 && this.m);
            frgAttachVideo = new FrgAttachPhoto();
            frgAttachVideo.Y0(bundleT13);
        }
        frgAttachVideo.Z.putBoolean("ru.ok.tamtam.extra.COMPAT_MODE", this.n);
        this.o.put(((o10) obj).q, new WeakReference(frgAttachVideo));
        return frgAttachVideo;
    }

    @Override // defpackage.fi5
    public final String h(int i) {
        return (String) this.j.get(i);
    }

    @Override // defpackage.fi5
    public final void i(Bundle bundle) {
        Bundle bundle2;
        o10 o10VarA;
        super.i(bundle);
        for (String str : bundle.keySet()) {
            if (!TextUtils.isEmpty(str) && str.startsWith("f")) {
                a aVarH = this.i.H(str, bundle);
                if ((aVarH instanceof FrgAttachView) && (bundle2 = aVarH.Z) != null && (o10VarA = fu7.a(bundle2.getByteArray("ru.ok.tamtam.extra.PHOTO_ATTACH"))) != null) {
                    this.o.put(o10VarA.q, new WeakReference((FrgAttachView) aVarH));
                }
            }
        }
    }

    public final void j(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            ((xm8) list.get(i)).a.D0.v();
        }
        List<xm8> list2 = this.k;
        if (z) {
            list2.addAll(list);
        } else {
            list2.addAll(0, list);
        }
        ArrayList arrayList = this.j;
        arrayList.clear();
        for (xm8 xm8Var : list2) {
            for (int i2 = 0; i2 < xm8Var.a.D0.v(); i2++) {
                arrayList.add(xm8Var.a.D0.u(i2).q);
            }
        }
    }

    public final FrgAttachView k(String str) {
        WeakReference weakReference = (WeakReference) this.o.get(str);
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (FrgAttachView) weakReference.get();
    }

    public final yia l(int i) {
        int i2 = 0;
        for (xm8 xm8Var : this.k) {
            if (xm8Var != null) {
                vo8 vo8Var = xm8Var.a;
                if (vo8Var.m()) {
                    for (int i3 = 0; i3 < vo8Var.D0.v(); i3++) {
                        o10 o10VarU = vo8Var.D0.u(i3);
                        if (i2 == i) {
                            if (o10VarU.g()) {
                                f10 f10Var = o10VarU.g;
                                if (f10Var.a()) {
                                    o10VarU = f10Var.g;
                                }
                            }
                            return new yia(o10VarU, xm8Var);
                        }
                        i2++;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }
}
