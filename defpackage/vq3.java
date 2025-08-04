package defpackage;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class vq3 extends LinearLayout implements ade {
    public static final /* synthetic */ k77[] o;
    public static final int w0;
    public final float a;
    public final ArrayList b;
    public final yj c;

    static {
        hc9 hc9Var = new hc9(vq3.class, "customTheme", "getCustomTheme()Lru/ok/tamtam/themes/TamTheme;");
        m7c.a.getClass();
        o = new k77[]{hc9Var};
        a24.X(24 * dh4.c().getDisplayMetrics().density);
        w0 = a24.X(8 * dh4.c().getDisplayMetrics().density);
    }

    public vq3(Context context) {
        super(context, null);
        this.a = getContext().getResources().getDimension(qmb.bottom_sheet_corner_radius);
        this.b = new ArrayList();
        this.c = new yj(6, this);
        setOrientation(1);
        E(this);
        setClipChildren(true);
        setClipToPadding(true);
        setClipToOutline(true);
        setOutlineProvider(new i32(this, 3));
        if (isInEditMode()) {
            int i = 12;
            a(p23.B(new oq3(new hge(avb.tt_sms_invite_text), Integer.valueOf(eob.btn_radio_off_mtrl), new xd3(8), i), new oq3(new hge(avb.tt_sms_invite_text), Integer.valueOf(R.drawable.ic_menu_save), new xd3(8), i)), null);
        }
    }

    private final wce getCurrentTheme() {
        wce customTheme = getCustomTheme();
        if (customTheme != null) {
            return customTheme;
        }
        if (isInEditMode()) {
            return db4.e0;
        }
        Context context = getContext();
        r7e r7eVar = wce.a0;
        return fja.E(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0038 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.List r12, defpackage.i26 r13) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq3.a(java.util.List, i26):void");
    }

    public final ArrayList<wia> getActions() {
        return this.b;
    }

    public final wce getCustomTheme() {
        k77 k77Var = o[0];
        return (wce) this.c.b;
    }

    public final void setCustomTheme(wce wceVar) {
        this.c.o1(this, o[0], wceVar);
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        int iIntValue;
        int iIntValue2;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            wia wiaVar = (wia) it.next();
            oq3 oq3Var = (oq3) wiaVar.a;
            View view = (View) wiaVar.b;
            if (oq3Var instanceof oq3) {
                view.setBackground(swb.C(getCurrentTheme().m, getCurrentTheme().i));
                AppCompatTextView appCompatTextView = (AppCompatTextView) view;
                Drawable drawable = (Drawable) cs.Z(0, appCompatTextView.getCompoundDrawables());
                if (drawable != null) {
                    wce currentTheme = getCurrentTheme();
                    vce vceVar = oq3Var.c;
                    if (vceVar != null) {
                        Integer num = (Integer) ((Map) currentTheme.f.T.getValue()).get(vceVar);
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        }
                        js.D(drawable, iIntValue2);
                    } else {
                        currentTheme.getClass();
                    }
                    iIntValue2 = Integer.valueOf(getCurrentTheme().w).intValue();
                    js.D(drawable, iIntValue2);
                }
                wce currentTheme2 = getCurrentTheme();
                vce vceVar2 = oq3Var.d;
                if (vceVar2 != null) {
                    Integer num2 = (Integer) ((Map) currentTheme2.f.T.getValue()).get(vceVar2);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                    appCompatTextView.setTextColor(iIntValue);
                } else {
                    currentTheme2.getClass();
                }
                iIntValue = Integer.valueOf(getCurrentTheme().F).intValue();
                appCompatTextView.setTextColor(iIntValue);
            }
        }
    }
}
