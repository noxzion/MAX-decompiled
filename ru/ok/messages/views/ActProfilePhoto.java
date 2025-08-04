package ru.ok.messages.views;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import defpackage.d5;
import defpackage.db4;
import defpackage.dh4;
import defpackage.eja;
import defpackage.i16;
import defpackage.i6;
import defpackage.js;
import defpackage.k93;
import defpackage.kjd;
import defpackage.mif;
import defpackage.mnc;
import defpackage.o2a;
import defpackage.pv0;
import defpackage.s5;
import defpackage.tg;
import defpackage.wce;
import defpackage.wo8;
import defpackage.xg9;
import defpackage.xhc;
import defpackage.yle;
import defpackage.yqb;
import defpackage.zhc;
import defpackage.zrb;
import java.lang.reflect.InvocationTargetException;
import ru.ok.messages.views.fragments.FrgProfilePhoto;

/* loaded from: classes2.dex */
public class ActProfilePhoto extends s5 implements i16, yle {
    public static final /* synthetic */ int c1 = 0;
    public View Z0;
    public mif a1;
    public tg b1;

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.yle
    public final mif a() {
        return this.a1;
    }

    @Override // defpackage.i16
    public final void c(boolean z, boolean z2, boolean z3) {
        if (z) {
            g0(null);
        } else {
            b0(null);
        }
        this.Z0.setVisibility(z ? 0 : 4);
        if (z) {
            this.b1.e((Toolbar) this.a1.b);
        } else {
            this.b1.r((Toolbar) this.a1.b);
        }
    }

    @Override // defpackage.i16
    public final void e() {
        c(((Toolbar) this.a1.b).getVisibility() != 0, true, false);
    }

    @Override // defpackage.i16
    public final boolean f() {
        return ((Toolbar) this.a1.b).getVisibility() == 0;
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        this.b1 = ((o2a) ((k93) this.O0.b)).c();
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        this.a1 = i0(zrb.act_profile_photo);
        g0(null);
        int i = xhc.b;
        f0(getResources().getColor(i));
        getWindow().setNavigationBarColor(getResources().getColor(i));
        mif mifVar = this.a1;
        pv0 pv0Var = new pv0(14);
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            toolbar.setOnMenuItemClickListener(pv0Var);
        }
        Toolbar toolbar2 = (Toolbar) this.a1.b;
        if (toolbar2 != null) {
            toolbar2.setBackgroundResource(i);
        }
        mif mifVar2 = this.a1;
        Drawable drawableQ = js.q(zhc.j, -1, this);
        Toolbar toolbar3 = (Toolbar) mifVar2.b;
        if (toolbar3 != null) {
            toolbar3.setNavigationIcon(drawableQ);
        }
        mif mifVar3 = this.a1;
        d5 d5Var = new d5(3, this);
        Toolbar toolbar4 = (Toolbar) mifVar3.b;
        if (toolbar4 != null) {
            toolbar4.setNavigationOnClickListener(d5Var);
        }
        TextView textView = (TextView) this.a1.o;
        if (textView != null) {
            textView.setTextColor(-1);
        }
        this.a1.m();
        Drawable navigationIcon = ((Toolbar) this.a1.b).getNavigationIcon();
        if (navigationIcon != null) {
            js.D(navigationIcon, -1);
        }
        mif mifVar4 = this.a1;
        Drawable drawableQ2 = js.q(zhc.Q, -1, this);
        Toolbar toolbar5 = (Toolbar) mifVar4.b;
        if (toolbar5 != null) {
            toolbar5.setOverflowIcon(drawableQ2);
        }
        if (bundle == null) {
            i6 i6Var = (i6) getIntent().getParcelableExtra("ru.ok.tamtam.extra.PHOTO_HOLDER");
            wo8 wo8Var = (wo8) getIntent().getParcelableExtra("ru.ok.tamtam.extra.EXTRA_CONTROL_MESSAGE_DB");
            if (i6Var == null) {
                throw new IllegalArgumentException("PhotoContentHolder must be non null");
            }
            FrgProfilePhoto frgProfilePhoto = new FrgProfilePhoto();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("ru.ok.tamtam.extra.CONTENT_HOLDER", i6Var);
            if (wo8Var != null) {
                bundle2.putParcelable("ru.ok.tamtam.extra.EXTRA_CONTROL_MSG_DB_PARC", wo8Var);
            }
            frgProfilePhoto.Y0(bundle2);
            kjd.c(P(), yqb.act_profile_photo__container, frgProfilePhoto, "ru.ok.messages.views.fragments.FrgProfilePhoto");
        }
        this.Z0 = findViewById(yqb.act_profile_photo__vw_top_bg);
        this.Z0.getLayoutParams().height = dh4.a(this) * 2;
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        super.onResume();
        xg9 xg9VarM = ((o2a) ((k93) this.O0.b)).m();
        mnc mncVar = mnc.AVATAR_VIEWER;
        eja ejaVar = eja.e;
        xg9VarM.f(mncVar, eja.e);
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        return db4.e0;
    }
}
