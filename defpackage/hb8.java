package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.e;
import androidx.mediarouter.app.f;
import androidx.mediarouter.app.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class hb8 extends f6c {
    public final AccelerateDecelerateInterpolator A0;
    public final /* synthetic */ jb8 B0;
    public final LayoutInflater X;
    public final Drawable Y;
    public final Drawable Z;
    public final ArrayList o = new ArrayList();
    public final Drawable w0;
    public final Drawable x0;
    public gb8 y0;
    public final int z0;

    public hb8(jb8 jb8Var) {
        this.B0 = jb8Var;
        this.X = LayoutInflater.from(jb8Var.C0);
        int i = tlb.mediaRouteDefaultIconDrawable;
        Context context = jb8Var.C0;
        this.Y = fc8.e(context, i);
        this.Z = fc8.e(context, tlb.mediaRouteTvIconDrawable);
        this.w0 = fc8.e(context, tlb.mediaRouteSpeakerIconDrawable);
        this.x0 = fc8.e(context, tlb.mediaRouteSpeakerGroupIconDrawable);
        this.z0 = context.getResources().getInteger(jrb.mr_cast_volume_slider_layout_animation_duration_ms);
        this.A0 = new AccelerateDecelerateInterpolator();
        F();
    }

    public final void C(View view, int i) {
        pa8 pa8Var = new pa8(view, i, view.getLayoutParams().height, 1);
        pa8Var.setAnimationListener(new la8(1, this));
        pa8Var.setDuration(this.z0);
        pa8Var.setInterpolator(this.A0);
        view.startAnimation(pa8Var);
    }

    public final Drawable D(xb8 xb8Var) {
        Uri uri = xb8Var.f;
        if (uri != null) {
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(this.B0.C0.getContentResolver().openInputStream(uri), null);
                if (drawableCreateFromStream != null) {
                    return drawableCreateFromStream;
                }
            } catch (IOException unused) {
                uri.toString();
            }
        }
        int i = xb8Var.m;
        return i != 1 ? i != 2 ? xb8Var.e() ? this.x0 : this.Y : this.w0 : this.Z;
    }

    public final void E() {
        jb8 jb8Var = this.B0;
        jb8Var.B0.clear();
        ArrayList arrayList = jb8Var.B0;
        ArrayList arrayList2 = jb8Var.z0;
        ArrayList arrayList3 = new ArrayList();
        wb8 wb8Var = jb8Var.x0.a;
        wb8Var.getClass();
        yb8.b();
        for (xb8 xb8Var : Collections.unmodifiableList(wb8Var.b)) {
            x3a x3aVarB = jb8Var.x0.b(xb8Var);
            if (x3aVarB != null && x3aVarB.A()) {
                arrayList3.add(xb8Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        m();
    }

    public final void F() {
        ArrayList arrayList = this.o;
        arrayList.clear();
        jb8 jb8Var = this.B0;
        this.y0 = new gb8(1, jb8Var.x0);
        ArrayList arrayList2 = jb8Var.y0;
        if (arrayList2.isEmpty()) {
            arrayList.add(new gb8(3, jb8Var.x0));
        } else {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(new gb8(3, (xb8) it.next()));
            }
        }
        ArrayList arrayList3 = jb8Var.z0;
        boolean z = false;
        if (!arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                xb8 xb8Var = (xb8) it2.next();
                if (!arrayList2.contains(xb8Var)) {
                    if (!z2) {
                        jb8Var.x0.getClass();
                        mb8 mb8VarA = xb8.a();
                        String strJ = mb8VarA != null ? mb8VarA.j() : null;
                        if (TextUtils.isEmpty(strJ)) {
                            strJ = jb8Var.C0.getString(nub.mr_dialog_groupable_header);
                        }
                        arrayList.add(new gb8(2, strJ));
                        z2 = true;
                    }
                    arrayList.add(new gb8(3, xb8Var));
                }
            }
        }
        ArrayList arrayList4 = jb8Var.A0;
        if (!arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                xb8 xb8Var2 = (xb8) it3.next();
                xb8 xb8Var3 = jb8Var.x0;
                if (xb8Var3 != xb8Var2) {
                    if (!z) {
                        xb8Var3.getClass();
                        mb8 mb8VarA2 = xb8.a();
                        String strK = mb8VarA2 != null ? mb8VarA2.k() : null;
                        if (TextUtils.isEmpty(strK)) {
                            strK = jb8Var.C0.getString(nub.mr_dialog_transferable_header);
                        }
                        arrayList.add(new gb8(2, strK));
                        z = true;
                    }
                    arrayList.add(new gb8(4, xb8Var2));
                }
            }
        }
        E();
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.o.size() + 1;
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        gb8 gb8Var;
        if (i == 0) {
            gb8Var = this.y0;
        } else {
            gb8Var = (gb8) this.o.get(i - 1);
        }
        return gb8Var.b;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        x3a x3aVarB;
        lb8 lb8Var;
        ArrayList arrayList = this.o;
        int i2 = (i == 0 ? this.y0 : (gb8) arrayList.get(i - 1)).b;
        boolean z = true;
        gb8 gb8Var = i == 0 ? this.y0 : (gb8) arrayList.get(i - 1);
        jb8 jb8Var = this.B0;
        int i3 = 0;
        if (i2 == 1) {
            jb8Var.K0.put(((xb8) gb8Var.a).c, (e) b7cVar);
            f fVar = (f) b7cVar;
            jb8 jb8Var2 = fVar.P0.B0;
            if (jb8Var2.h1 && Collections.unmodifiableList(jb8Var2.x0.u).size() > 1) {
                i3 = fVar.O0;
            }
            View view = fVar.a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i3;
            view.setLayoutParams(layoutParams);
            xb8 xb8Var = (xb8) gb8Var.a;
            fVar.A(xb8Var);
            fVar.N0.setText(xb8Var.d);
            return;
        }
        if (i2 == 2) {
            ((fb8) b7cVar).J0.setText(gb8Var.a.toString());
            return;
        }
        float f = 1.0f;
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            eb8 eb8Var = (eb8) b7cVar;
            xb8 xb8Var2 = (xb8) gb8Var.a;
            eb8Var.O0 = xb8Var2;
            ImageView imageView = eb8Var.K0;
            imageView.setVisibility(0);
            eb8Var.L0.setVisibility(4);
            hb8 hb8Var = eb8Var.P0;
            List listUnmodifiableList = Collections.unmodifiableList(hb8Var.B0.x0.u);
            if (listUnmodifiableList.size() == 1 && listUnmodifiableList.get(0) == xb8Var2) {
                f = eb8Var.N0;
            }
            View view2 = eb8Var.J0;
            view2.setAlpha(f);
            view2.setOnClickListener(new jsc(8, eb8Var));
            imageView.setImageDrawable(hb8Var.D(xb8Var2));
            eb8Var.M0.setText(xb8Var2.d);
            return;
        }
        jb8Var.K0.put(((xb8) gb8Var.a).c, (e) b7cVar);
        g gVar = (g) b7cVar;
        xb8 xb8Var3 = (xb8) gb8Var.a;
        hb8 hb8Var2 = gVar.W0;
        jb8 jb8Var3 = hb8Var2.B0;
        if (xb8Var3 == jb8Var3.x0 && Collections.unmodifiableList(xb8Var3.u).size() > 0) {
            Iterator it = Collections.unmodifiableList(xb8Var3.u).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xb8 xb8Var4 = (xb8) it.next();
                if (!jb8Var3.z0.contains(xb8Var4)) {
                    xb8Var3 = xb8Var4;
                    break;
                }
            }
        }
        gVar.A(xb8Var3);
        Drawable drawableD = hb8Var2.D(xb8Var3);
        ImageView imageView2 = gVar.O0;
        imageView2.setImageDrawable(drawableD);
        gVar.Q0.setText(xb8Var3.d);
        CheckBox checkBox = gVar.S0;
        checkBox.setVisibility(0);
        boolean zD = gVar.D(xb8Var3);
        boolean z2 = !jb8Var3.B0.contains(xb8Var3) && (!gVar.D(xb8Var3) || Collections.unmodifiableList(jb8Var3.x0.u).size() >= 2) && (!gVar.D(xb8Var3) || ((x3aVarB = jb8Var3.x0.b(xb8Var3)) != null && ((lb8Var = (lb8) x3aVarB.b) == null || lb8Var.c)));
        checkBox.setChecked(zD);
        gVar.P0.setVisibility(4);
        imageView2.setVisibility(0);
        View view3 = gVar.N0;
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        gVar.K0.setEnabled(z2 || zD);
        if (!z2 && !zD) {
            z = false;
        }
        gVar.L0.setEnabled(z);
        jsc jscVar = gVar.V0;
        view3.setOnClickListener(jscVar);
        checkBox.setOnClickListener(jscVar);
        if (zD && !gVar.J0.e()) {
            i3 = gVar.U0;
        }
        RelativeLayout relativeLayout = gVar.R0;
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i3;
        relativeLayout.setLayoutParams(layoutParams2);
        float f2 = gVar.T0;
        view3.setAlpha((z2 || zD) ? 1.0f : f2);
        if (!z2 && zD) {
            f = f2;
        }
        checkBox.setAlpha(f);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.X;
        if (i == 1) {
            return new f(this, layoutInflater.inflate(trb.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new fb8(layoutInflater.inflate(trb.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new g(this, layoutInflater.inflate(trb.mr_cast_route_item, viewGroup, false));
        }
        if (i != 4) {
            return null;
        }
        return new eb8(this, layoutInflater.inflate(trb.mr_cast_group_item, viewGroup, false));
    }

    @Override // defpackage.f6c
    public final void y(b7c b7cVar) {
        this.B0.K0.values().remove(b7cVar);
    }
}
