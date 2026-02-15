package com.example.accounting.feature.accounts

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.accounting.core.base.BaseFragment
import com.example.accounting.feature.accounts.databinding.FragmentAccountListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AccountListFragment : BaseFragment<FragmentAccountListBinding>(
    FragmentAccountListBinding::inflate
) {
    private val viewModel: AccountViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeViewModel()
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.accounts.collectLatest {
                // Update UI or adapter
            }
        }
    }
}
