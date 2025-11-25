package me.tvspark.utils.wrapper;

import android.support.design.widget.AppBarLayout;

/* loaded from: classes.dex */
public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {
    private State Ln = State.IDLE;

    /* loaded from: classes.dex */
    public enum State {
        EXPANDED,
        COLLAPSED,
        IDLE
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State state);

    @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            if (this.Ln != State.EXPANDED) {
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.EXPANDED);
            }
            this.Ln = State.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            if (this.Ln != State.COLLAPSED) {
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.COLLAPSED);
            }
            this.Ln = State.COLLAPSED;
        } else {
            if (this.Ln != State.IDLE) {
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.IDLE);
            }
            this.Ln = State.IDLE;
        }
    }
}
