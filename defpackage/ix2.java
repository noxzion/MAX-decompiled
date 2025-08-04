package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ix2 implements ViewGroup.OnHierarchyChangeListener {
    public ViewGroup.OnHierarchyChangeListener a;
    public final /* synthetic */ ChipGroup b;

    public ix2(ChipGroup chipGroup) {
        this.b = chipGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        ChipGroup chipGroup = this.b;
        if (view == chipGroup && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                WeakHashMap weakHashMap = eaf.a;
                view2.setId(View.generateViewId());
            }
            lga lgaVar = chipGroup.z0;
            Chip chip = (Chip) view2;
            ((HashMap) lgaVar.c).put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                lgaVar.f(chip);
            }
            chip.setInternalOnCheckedChangeListener(new lhd(9, lgaVar));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        ChipGroup chipGroup = this.b;
        if (view == chipGroup && (view2 instanceof Chip)) {
            lga lgaVar = chipGroup.z0;
            Chip chip = (Chip) view2;
            lgaVar.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            ((HashMap) lgaVar.c).remove(Integer.valueOf(chip.getId()));
            ((HashSet) lgaVar.o).remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
