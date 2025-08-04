package defpackage;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.b;
import java.util.List;
import ru.ok.messages.settings.FrgBaseSettings;

/* loaded from: classes2.dex */
public final class z5d extends f6c {
    public final LayoutInflater X;
    public final FrgBaseSettings Y;
    public final List o;

    public z5d(b bVar, List list, FrgBaseSettings frgBaseSettings) {
        this.o = list;
        this.X = LayoutInflater.from(bVar);
        this.Y = frgBaseSettings;
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.o.size();
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        return ((e4d) this.o.get(i)).Y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) throws Resources.NotFoundException {
        int i2 = b7cVar.Y;
        List list = this.o;
        if (i2 != 4) {
            if (i2 != 9) {
                ((g4d) b7cVar).A((e4d) list.get(i), i == list.size() - 1);
                return;
            }
            sq0 sq0Var = (sq0) b7cVar;
            e4d e4dVar = (e4d) list.get(i);
            sq0Var.K0 = e4dVar;
            if (!sq0Var.L0) {
                sq0Var.J0.setProgress(((Integer) e4dVar.X).intValue());
            }
            e4dVar.getClass();
            return;
        }
        ga7 ga7Var = (ga7) b7cVar;
        e4d e4dVar2 = (e4d) list.get(i);
        ga7Var.P0 = e4dVar2;
        ga7Var.O0.setText(e4dVar2.b);
        SwitchCompat switchCompat = ga7Var.L0;
        switchCompat.setOnCheckedChangeListener(null);
        switchCompat.setChecked(((Integer) ga7Var.P0.X).intValue() != 0);
        switchCompat.setOnCheckedChangeListener(new nw2(2, ga7Var));
        ga7Var.P0.getClass();
        switchCompat.setEnabled(true);
        int iIntValue = ((Integer) ga7Var.P0.X).intValue();
        byte b = iIntValue != 0;
        ga7Var.N0.setVisibility(b != false ? 0 : 8);
        if (b != false) {
            ga7Var.J0.setColor(iIntValue);
        }
        ga7Var.P0.getClass();
        View view = ga7Var.a;
        view.setEnabled(true);
        ga7Var.P0.getClass();
        view.setAlpha(1.0f);
        ga7Var.M0.setVisibility(ga7Var.P0.Z ? 0 : 8);
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.X;
        if (i == 3) {
            return new g4d(layoutInflater.inflate(zrb.row_setting_header, viewGroup, false), null);
        }
        if (i == 6) {
            return new jgb(layoutInflater.inflate(zrb.row_setting_progress, viewGroup, false), null);
        }
        FrgBaseSettings frgBaseSettings = this.Y;
        if (i == 4) {
            return new ga7(layoutInflater.inflate(zrb.row_setting_led, viewGroup, false), frgBaseSettings);
        }
        if (i == 7) {
            return new ow2(layoutInflater.inflate(zrb.row_setting_contact, viewGroup, false), frgBaseSettings, 1);
        }
        if (i == 9) {
            return new sq0(layoutInflater.inflate(zrb.row_setting_brightness, viewGroup, false), frgBaseSettings);
        }
        if (i == 8) {
            return new ow2(layoutInflater.inflate(zrb.row_setting_theme, viewGroup, false), frgBaseSettings, 3);
        }
        View viewInflate = layoutInflater.inflate(zrb.row_setting, viewGroup, false);
        return i == 2 ? new ow2((ViewGroup) viewInflate, layoutInflater, frgBaseSettings, 0) : i == 1 ? new bge((ViewGroup) viewInflate, layoutInflater, frgBaseSettings) : i == 10 ? new ow2((ViewGroup) viewInflate, layoutInflater, frgBaseSettings, 2) : new g4d(viewInflate, frgBaseSettings);
    }
}
