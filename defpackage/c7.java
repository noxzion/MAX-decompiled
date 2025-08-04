package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class c7 implements b4e {
    public char Y;
    public CharSequence a;
    public CharSequence b;
    public Intent c;
    public char o;
    public Drawable w0;
    public final Context x0;
    public CharSequence y0;
    public CharSequence z0;
    public int X = 4096;
    public int Z = 4096;
    public ColorStateList A0 = null;
    public PorterDuff.Mode B0 = null;
    public boolean C0 = false;
    public boolean D0 = false;
    public int E0 = 16;

    public c7(Context context, CharSequence charSequence) {
        this.x0 = context;
        this.a = charSequence;
    }

    @Override // defpackage.b4e
    public final b4e a(o7 o7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.b4e
    public final o7 b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.w0;
        if (drawable != null) {
            if (this.C0 || this.D0) {
                this.w0 = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.w0 = drawableMutate;
                if (this.C0) {
                    um4.h(drawableMutate, this.A0);
                }
                if (this.D0) {
                    um4.i(this.w0, this.B0);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.Z;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.Y;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.y0;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.w0;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.A0;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.B0;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.X;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.b;
        return charSequence != null ? charSequence : this.a;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.z0;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.E0 & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.E0 & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.E0 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.E0 & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.Y = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.E0 = (z ? 1 : 0) | (this.E0 & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.E0 = (z ? 2 : 0) | (this.E0 & (-3));
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final b4e setContentDescription(CharSequence charSequence) {
        this.y0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.E0 = (z ? 16 : 0) | (this.E0 & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.w0 = drawable;
        c();
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.A0 = colorStateList;
        this.C0 = true;
        c();
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.B0 = mode;
        this.D0 = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.o = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.o = c;
        this.Y = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.b = charSequence;
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final b4e setTooltipText(CharSequence charSequence) {
        this.z0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.E0 = (this.E0 & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.Y = Character.toLowerCase(c);
        this.Z = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.y0 = charSequence;
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.o = c;
        this.X = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.a = this.x0.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.z0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.w0 = gq3.b(this.x0, i);
        c();
        return this;
    }

    @Override // defpackage.b4e, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.o = c;
        this.X = KeyEvent.normalizeMetaState(i);
        this.Y = Character.toLowerCase(c2);
        this.Z = KeyEvent.normalizeMetaState(i2);
        return this;
    }
}
