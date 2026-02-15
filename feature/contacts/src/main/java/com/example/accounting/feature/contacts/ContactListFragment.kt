package com.example.accounting.feature.contacts

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.accounting.core.base.BaseFragment
import com.example.accounting.feature.contacts.databinding.FragmentContactListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ContactListFragment : BaseFragment<FragmentContactListBinding>(
    FragmentContactListBinding::inflate
) {
    private val viewModel: ContactViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeViewModel()
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.contacts.collectLatest {
                // Update UI or adapter
            }
        }
    }
}
