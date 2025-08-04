package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import one.me.sdk.uikit.common.button.OneMeTitleSubtitleButton;

/* loaded from: classes2.dex */
public final class ef9 extends v2 implements gx2, xhe {
    public static final int C0 = zrb.layout_send_location;
    public hm7 A0;
    public final fq3 B0;
    public Group X;
    public TextView Y;
    public ImageButton Z;
    public final boolean o;
    public ChipGroup w0;
    public OneMeTitleSubtitleButton x0;
    public Chip y0;
    public Chip z0;

    public ef9(Context context, boolean z) {
        super(context);
        this.B0 = new fq3(new ss8(9, this));
        this.o = z;
    }

    public final void A(hm7 hm7Var) throws IOException {
        this.A0 = hm7Var;
        int iT = hr1.t(hm7Var.d);
        if (iT == 1) {
            this.X.setVisibility(8);
            this.x0.setTitle(((Context) this.b).getString(this.o ? cic.I2 : cic.t2));
        } else if (iT == 2) {
            this.X.setVisibility(0);
            this.x0.setTitle((CharSequence) this.B0.get());
            int iOrdinal = hm7Var.e.ordinal();
            if (iOrdinal == 0) {
                ChipGroup chipGroup = this.w0;
                int i = yqb.layout_send_location__duration_20m;
                lga lgaVar = chipGroup.z0;
                iw7 iw7Var = (iw7) ((HashMap) lgaVar.c).get(Integer.valueOf(i));
                if (iw7Var != null && lgaVar.f(iw7Var)) {
                    lgaVar.m();
                }
            } else if (iOrdinal == 1) {
                ChipGroup chipGroup2 = this.w0;
                int i2 = yqb.layout_send_location__duration_1h;
                lga lgaVar2 = chipGroup2.z0;
                iw7 iw7Var2 = (iw7) ((HashMap) lgaVar2.c).get(Integer.valueOf(i2));
                if (iw7Var2 != null && lgaVar2.f(iw7Var2)) {
                    lgaVar2.m();
                }
            } else if (iOrdinal == 2) {
                ChipGroup chipGroup3 = this.w0;
                int i3 = yqb.layout_send_location__duration_3h;
                lga lgaVar3 = chipGroup3.z0;
                iw7 iw7Var3 = (iw7) ((HashMap) lgaVar3.c).get(Integer.valueOf(i3));
                if (iw7Var3 != null && lgaVar3.f(iw7Var3)) {
                    lgaVar3.m();
                }
            } else if (iOrdinal == 3) {
                ChipGroup chipGroup4 = this.w0;
                int i4 = yqb.layout_send_location__duration_24h;
                lga lgaVar4 = chipGroup4.z0;
                iw7 iw7Var4 = (iw7) ((HashMap) lgaVar4.c).get(Integer.valueOf(i4));
                if (iw7Var4 != null && lgaVar4.f(iw7Var4)) {
                    lgaVar4.m();
                }
            } else if (iOrdinal == 4) {
                ChipGroup chipGroup5 = this.w0;
                int i5 = yqb.layout_send_location__duration_no_limit;
                lga lgaVar5 = chipGroup5.z0;
                iw7 iw7Var5 = (iw7) ((HashMap) lgaVar5.c).get(Integer.valueOf(i5));
                if (iw7Var5 != null && lgaVar5.f(iw7Var5)) {
                    lgaVar5.m();
                }
            }
            B();
        }
        if (hm7Var.i) {
            this.z0.setVisibility(8);
            this.y0.setVisibility(0);
        } else {
            this.z0.setVisibility(0);
            this.y0.setVisibility(8);
        }
    }

    public final void B() {
        int checkedChipId = this.w0.getCheckedChipId();
        int i = yqb.layout_send_location__duration_20m;
        Context context = (Context) this.b;
        this.x0.setSubtitle(context.getString(cic.z2, checkedChipId == i ? xs7.r(fsb.tt_dates_minutes, (int) gm7.c.a, context) : checkedChipId == yqb.layout_send_location__duration_1h ? xs7.r(fsb.tt_dates_hours, (int) gm7.o.a, context) : checkedChipId == yqb.layout_send_location__duration_3h ? xs7.r(fsb.tt_dates_hours, (int) gm7.X.a, context) : checkedChipId == yqb.layout_send_location__duration_24h ? xs7.r(fsb.tt_dates_hours, (int) gm7.Y.a, context) : checkedChipId == yqb.layout_send_location__duration_no_limit ? context.getString(cic.r0) : ""));
    }

    @Override // defpackage.xhe
    public final void c() {
        View view = (View) this.c;
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        this.Y.setTextColor(wceVarE.J);
        ChipGroup chipGroup = this.w0;
        int childCount = chipGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = chipGroup.getChildAt(i);
            if (childAt instanceof Chip) {
                Chip chip = (Chip) childAt;
                chip.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{wceVarE.m, wceVarE.F}));
                chip.setChipBackgroundColor(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{wceVarE.k, wceVarE.H}));
            }
        }
        this.Z.setColorFilter(wceVarE.J, PorterDuff.Mode.SRC_IN);
        this.Z.setBackground(wceVarE.a());
    }

    @Override // defpackage.v2
    public final void n() throws IOException {
        this.X = (Group) ((View) this.c).findViewById(yqb.layout_send_location__live_group);
        this.Y = (TextView) ((View) this.c).findViewById(yqb.layout_send_location__tv_pick_duration);
        this.Z = (ImageButton) ((View) this.c).findViewById(yqb.layout_send_location__cancel_button);
        this.w0 = (ChipGroup) ((View) this.c).findViewById(yqb.layout_send_location__cp_duration);
        OneMeTitleSubtitleButton oneMeTitleSubtitleButton = (OneMeTitleSubtitleButton) ((View) this.c).findViewById(yqb.layout_send_location__send_button);
        this.x0 = oneMeTitleSubtitleButton;
        int i = cic.z2;
        Context context = (Context) this.b;
        String string = context.getString(i);
        int i2 = cic.I2;
        oneMeTitleSubtitleButton.j(string, context.getString(i2));
        ((Chip) ((View) this.c).findViewById(yqb.layout_send_location__duration_20m)).setText(xs7.r(fsb.tt_dates_minutes, (int) gm7.c.a, context));
        ((Chip) ((View) this.c).findViewById(yqb.layout_send_location__duration_1h)).setText(xs7.r(fsb.tt_dates_hours, (int) gm7.o.a, context));
        ((Chip) ((View) this.c).findViewById(yqb.layout_send_location__duration_3h)).setText(xs7.r(fsb.tt_dates_hours, (int) gm7.X.a, context));
        Chip chip = (Chip) ((View) this.c).findViewById(yqb.layout_send_location__duration_24h);
        this.z0 = chip;
        chip.setText(xs7.r(fsb.tt_dates_hours, (int) gm7.Y.a, context));
        this.y0 = (Chip) ((View) this.c).findViewById(yqb.layout_send_location__duration_no_limit);
        final int i3 = 0;
        a24.Z(this.x0, 300L, new View.OnClickListener(this) { // from class: cf9
            public final /* synthetic */ ef9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        Iterator it = ((Set) this.b.a).iterator();
                        while (it.hasNext()) {
                            ((af9) it.next()).o(new ai0(5));
                        }
                        break;
                    default:
                        Iterator it2 = ((Set) this.b.a).iterator();
                        while (it2.hasNext()) {
                            ((af9) it2.next()).o(new ai0(4));
                        }
                        break;
                }
            }
        });
        final int i4 = 1;
        a24.Z(this.Z, 300L, new View.OnClickListener(this) { // from class: cf9
            public final /* synthetic */ ef9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        Iterator it = ((Set) this.b.a).iterator();
                        while (it.hasNext()) {
                            ((af9) it.next()).o(new ai0(5));
                        }
                        break;
                    default:
                        Iterator it2 = ((Set) this.b.a).iterator();
                        while (it2.hasNext()) {
                            ((af9) it2.next()).o(new ai0(4));
                        }
                        break;
                }
            }
        });
        this.w0.setOnCheckedChangeListener(this);
        c();
        ((View) this.c).setOnTouchListener(new df9());
        if (!this.o) {
            i2 = cic.t2;
        }
        this.x0.setTitle(context.getString(i2));
    }
}
