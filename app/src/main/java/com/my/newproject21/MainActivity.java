package com.my.newproject21;

import android.app.*;
import android.os.*;
import android.view.*;
import android.view.View.*;
import android.widget.*;
import android.content.*;
import android.graphics.*;
import android.media.*;
import android.net.*;
import android.text.*;
import android.util.*;
import android.webkit.*;
import android.animation.*;
import android.view.animation.*;
import java.util.*;
import java.text.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.slider.Slider;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.search.SearchBar;

public class MainActivity extends AppCompatActivity {
	
	
	private Toolbar _toolbar;
	
	private LottieAnimationView lottie2;
	private CircularProgressIndicator circularprogress1;
	private LinearProgressIndicator linearprogress1;
	private Slider slider1;
	private RangeSlider rangeslider1;
	private SearchBar searchbar1;
	private SearchBar searchbar2;
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		_enableEdgeToEdge();
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		_applyWindowInsets();
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		
		_toolbar = (Toolbar) findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				getOnBackPressedDispatcher().onBackPressed();
			}
		});
		lottie2 = (LottieAnimationView) findViewById(R.id.lottie2);
		circularprogress1 = (CircularProgressIndicator) findViewById(R.id.circularprogress1);
		linearprogress1 = (LinearProgressIndicator) findViewById(R.id.linearprogress1);
		slider1 = (Slider) findViewById(R.id.slider1);
		rangeslider1 = (RangeSlider) findViewById(R.id.rangeslider1);
		searchbar1 = (SearchBar) findViewById(R.id.searchbar1);
		searchbar2 = (SearchBar) findViewById(R.id.searchbar2);
	}
	private void initializeLogic() {
        _applyGenerationAttributes();
	}
	
	@SuppressWarnings("deprecation")
	private void _enableEdgeToEdge() {
		androidx.core.view.WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
		getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);
		getWindow().setNavigationBarColor(android.graphics.Color.TRANSPARENT);
		if (android.os.Build.VERSION.SDK_INT >= 29) {
			getWindow().setNavigationBarContrastEnforced(false);
		}
		if (android.os.Build.VERSION.SDK_INT >= 28) {
			android.view.WindowManager.LayoutParams _lp = getWindow().getAttributes();
			_lp.layoutInDisplayCutoutMode = android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
			getWindow().setAttributes(_lp);
		}
		boolean _night = (getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK) == android.content.res.Configuration.UI_MODE_NIGHT_YES;
		androidx.core.view.WindowInsetsControllerCompat _bars = androidx.core.view.WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
		if (_bars != null) {
			_bars.setAppearanceLightStatusBars(!_night);
			_bars.setAppearanceLightNavigationBars(!_night);
		}
	}
	
	private void _applyWindowInsets() {
		final android.view.View _content = findViewById(android.R.id.content);
		if (_content == null) return;
		final int _padL = _content.getPaddingLeft();
		final int _padT = _content.getPaddingTop();
		final int _padR = _content.getPaddingRight();
		final int _padB = _content.getPaddingBottom();
		// the app bar reaches under the status bar: it takes the top inset, the content does not
		final android.view.View _appBarChild = findViewById(R.id._toolbar);
		final android.view.View _appBar = (_appBarChild != null && _appBarChild.getParent() instanceof android.view.View) ? (android.view.View) _appBarChild.getParent() : null;
		final int _barTop = _appBar != null ? _appBar.getPaddingTop() : 0;
		if (_appBar != null && _appBar.getBackground() == null && _appBarChild.getBackground() instanceof android.graphics.drawable.ColorDrawable) {
			_appBar.setBackgroundColor(((android.graphics.drawable.ColorDrawable) _appBarChild.getBackground()).getColor());
		}
		androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(_content, new androidx.core.view.OnApplyWindowInsetsListener() {
			@Override
			public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View _v, androidx.core.view.WindowInsetsCompat _insets) {
				androidx.core.graphics.Insets _sys = _insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars() | androidx.core.view.WindowInsetsCompat.Type.displayCutout());
				androidx.core.graphics.Insets _ime = _insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.ime());
				int _top = _sys.top;
				if (_appBar != null) {
					_appBar.setPadding(_appBar.getPaddingLeft(), _barTop + _top, _appBar.getPaddingRight(), _appBar.getPaddingBottom());
					_top = 0;
				}
				_v.setPadding(_padL + _sys.left, _padT + _top, _padR + _sys.right, _padB + Math.max(_sys.bottom, _ime.bottom));
				return androidx.core.view.WindowInsetsCompat.CONSUMED;
			}
		});
		androidx.core.view.ViewCompat.requestApplyInsets(_content);
	}
	
	// onActivityResult / startActivityForResult are deprecated: the Activity Result API keeps the same request codes
	private static int _pendingRequestCode = -1;
	private final androidx.activity.result.ActivityResultLauncher<Intent> _resultLauncher = registerForActivityResult(
	new androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult(),
	new androidx.activity.result.ActivityResultCallback<androidx.activity.result.ActivityResult>() {
		@Override
		public void onActivityResult(androidx.activity.result.ActivityResult _result) {
			int _code = _pendingRequestCode;
			_pendingRequestCode = -1;
			_handleActivityResult(_code, _result.getResultCode(), _result.getData());
		}
	});
	
	private void _startForResult(Intent _intent, int _requestCode) {
		_pendingRequestCode = _requestCode;
		_resultLauncher.launch(_intent);
	}
	
	private void _handleActivityResult(int _requestCode, int _resultCode, Intent _data) {
		switch (_requestCode) {
			
			default:
			break;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input){
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels(){
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels(){
		return getResources().getDisplayMetrics().heightPixels;
	}
	

    private void _applyGenerationAttributes() {
    }

}
